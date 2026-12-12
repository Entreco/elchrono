import SwiftUI
import KotlinModules

@available(iOS 27.1, *)
final class FoldObservingView: UIView {
    var onRegionChanged: ((CGRect?, CGSize) -> Void)?
    private var lastBounds: CGRect = .null
    private var lastRegion: CGRect?
    private var lastSize: CGSize = .zero

    override func didMoveToWindow() {
        super.didMoveToWindow()
        if window == nil {
            lastBounds = .null
            lastRegion = nil
            lastSize = .zero
            onRegionChanged?(nil, .zero)
        } else {
            setNeedsUpdateConstraints()
        }
    }

    override func layoutSubviews() {
        super.layoutSubviews()
        if bounds != lastBounds {
            lastBounds = bounds
            setNeedsUpdateConstraints()
        }
    }

    override func updateConstraints() {
        let regions = reservedRegions(kind: .division)
        let horizontal = regions.filter {
            let frame = $0.frame
            return frame.width > frame.height &&
                frame.minX <= bounds.minX && frame.maxX >= bounds.maxX &&
                frame.minY > bounds.minY && frame.maxY < bounds.maxY
        }
        let region = horizontal.count == 1 ? horizontal[0].frame : nil
        let size = bounds.size
        if region != lastRegion || size != lastSize {
            lastRegion = region
            lastSize = size
            DispatchQueue.main.async { [weak self] in
                guard let self, self.window != nil,
                      self.lastRegion == region, self.lastSize == size else { return }
                self.onRegionChanged?(region, size)
            }
        }
        super.updateConstraints()
    }
}

final class ComposeHostController: UIViewController {
    private let regionSource = TabletopRegionSource()

    override func viewDidLoad() {
        super.viewDidLoad()
        let controller = ViewControllerKt.ViewController(tabletopRegionSource: regionSource)
        addChild(controller)
        controller.view.translatesAutoresizingMaskIntoConstraints = false
        view.addSubview(controller.view)
        NSLayoutConstraint.activate([
            controller.view.leadingAnchor.constraint(equalTo: view.leadingAnchor),
            controller.view.trailingAnchor.constraint(equalTo: view.trailingAnchor),
            controller.view.topAnchor.constraint(equalTo: view.topAnchor),
            controller.view.bottomAnchor.constraint(equalTo: view.bottomAnchor),
        ])
        controller.didMove(toParent: self)
        if #available(iOS 27.1, *) {
            let observer = FoldObservingView()
            observer.isUserInteractionEnabled = false
            observer.translatesAutoresizingMaskIntoConstraints = false
            observer.onRegionChanged = { [weak self] region, size in
                guard let self else { return }
                if let region {
                    self.regionSource.update(top: region.minY, bottom: region.maxY, width: size.width, height: size.height)
                } else {
                    self.regionSource.clear()
                }
            }
            view.addSubview(observer)
            NSLayoutConstraint.activate([
                observer.leadingAnchor.constraint(equalTo: view.leadingAnchor),
                observer.trailingAnchor.constraint(equalTo: view.trailingAnchor),
                observer.topAnchor.constraint(equalTo: view.topAnchor),
                observer.bottomAnchor.constraint(equalTo: view.bottomAnchor),
            ])
        }
    }
}

struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> some UIViewController {
        ComposeHostController()
    }
    func updateUIViewController(_ uiViewController: UIViewControllerType, context: Context) {}
}

struct ContentView: View {
    var body: some View {
        ComposeView().ignoresSafeArea()
    }
}

@main
struct iosApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
