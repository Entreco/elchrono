# V2 caregiver remote-control feasibility and threat assessment

| Field | Value |
|---|---|
| Document ID | M3-DOC-009 |
| Revision | 0.1 |
| Document owner | @Entreco |
| Author | Copilot; human accountability remains with the owner |
| Required reviewers | Security, privacy, architecture/platform, provider policy/licensing, accessibility, usability, safeguarding and software-safety; appointments and competence confirmation pending |
| Approver | @Entreco, after required reviews and findings resolution |
| Related issue | Not yet assigned |
| Review PR | Not yet opened |

Lifecycle status is derived from branch and PR context; see
[document controls](../governance/document-control.md#lifecycle-and-approval).

## Purpose and evidence

This is a documentation-only assessment of the proposed v2
[caregiver and patient needs](../product/requirements.md#proposed-v2-user-needs).
It selects no solution and establishes no platform support, provider approval,
secure implementation, usability result, or release readiness. The current v1
baseline remains unchanged. Security has priority over simplicity; both
require explicit verification and human review.

On 2026-11-26, the product owner relayed positive client feedback about the
hosted browser demonstration and the need for protected Settings, operation
outside the room, and remotely initiated music/video. The feedback is a
reported input, not a recorded caregiver task, broad preference, or validation.
The owner's subsequent v2 direction is documented in M2-DOC-001.

Sources below were consulted on 2026-11-26. No device pairing, provider
account, SDK, network capture, penetration test, or runtime experiment was
performed. Current provider/platform terms and supported versions must be
rechecked for the actual release.

## Candidate system and trust boundaries

The patient-facing display shows the timer and provides patient volume access.
An authorized caregiver uses an interface, potentially on a phone, to change
Settings, control the timer and request media. The display, caregiver device,
local network, operating systems, external provider apps/services and any
commissioning mechanism are distinct trust boundaries. Discovery data, network
membership, proximity, QR codes, and device names alone do not authenticate a
caregiver or authorize a command.

Assets include correct timer state and settings, display/device identity,
caregiver authorization and keys, provider credentials and access grants,
media selections, and a minimum-necessary device inventory. Avoid patient
identity, room names that identify people, diagnostics containing tokens, and
telemetry by default. A provider may independently process account, device,
content and network information; consent, disclosures, retention, disconnection
and deletion must be assessed for each selected flow.

| Alternative | Opportunity | Security, usability and feasibility questions |
|---|---|---|
| Remote-only caregiver interface | No ordinary Settings entry on the patient display; phone-based workflow can operate outside the room. | First enrollment, caregiver loss, phone failure and access recovery need an authenticated, accessible process. It cannot itself prevent OS settings, physical controls or external apps being reached. |
| Protected on-device Settings plus remote interface | May provide local recovery and reduce dependence on a phone. | A PIN is one possibility, not a selected control; observation, guessing, lockout, recovery, accessible entry and hardware/OS escape need threat review. A hidden button is not authorization. |
| Local network discovery plus authenticated encrypted connection | Can support a phone on the same permitted network; sockets are a possible transport. | Network isolation, multicast filtering, certificate/key provisioning, browser-to-local access, server hosting and offline behavior differ by platform. TLS without verified peer identity is insufficient. A hosted web page cannot be assumed to provide a local listening service. |
| BLE | May aid nearby discovery or communication without a shared Wi-Fi network. | Range through walls and background delivery are unpredictable; device roles, permissions, browser support, secure pairing and identity binding must be established per target. Proximity is not proof of authorization. |
| Hybrid: BLE or displayed code for commissioning, network for commands | Could separate simple discovery from a more capable data channel. | Inherits both mechanisms' failure modes; bind the authenticated identity to the intended display and protect the bootstrap from substitution and replay. No unreviewed downgrade. |

Manual selection or a displayed code may help if discovery fails, but a code
alone is not necessarily a secure trust anchor. Compare these alternatives in
real environments before selecting one. Internet-wide control is future scope;
the nearby-control need does not require a cloud service, remote relay, account
or internet connection. Provider authorization or media playback may require
internet. The timer itself must remain independent of a network connection.

## Platform and provider constraints

| Surface | Evidence and outstanding work |
|---|---|
| Browser | [Web Bluetooth](https://developer.mozilla.org/en-US/docs/Web/API/Web_Bluetooth_API) requires a secure context, user permission and transient activation for `requestDevice`; browser availability is not universal. A browser page's local-network reachability, secure WebSocket identity and discovery need current browser-specific evaluation. Do not equate HTTPS hosting with a working secure local connection. |
| Android / Android TV | [Android Bluetooth permissions](https://developer.android.com/develop/connectivity/bluetooth/bt-permissions) vary with target SDK and operations; Android 12+ uses runtime nearby-device permissions for applicable scan, advertise and connect actions. Device roles, network discovery, background execution and TV behavior remain untested. |
| iOS / Apple TV | [Apple local-network privacy](https://developer.apple.com/documentation/technotes/tn3179-understanding-local-network-privacy) describes permission prompts for iOS and macOS, Bonjour declarations and an iOS multicast entitlement for applicable operations; its table does not apply that local-network-privacy feature to tvOS. BLE roles and app lifecycle on each platform remain untested. Apple TV has no configured El Chrono target; see [M3-DOC-007](platform-architecture-and-support-matrix.md). |
| Desktop | OS scope, permissions, discovery, network restrictions and packaging remain undecided; a browser demonstration does not verify a JVM implementation. |
| Spotify | Official [Android SDK](https://developer.spotify.com/documentation/android) and [iOS SDK](https://developer.spotify.com/documentation/ios) describe authorized App Remote control of the Spotify app. These are platform-specific paths, not proof that a caregiver phone can control a separate patient device or TV. Device routing, subscriptions, provider policies and cross-device authorization require separate evidence. |
| YouTube | The reviewed [IFrame API](https://developers.google.com/youtube/iframe_api_reference) controls an embedded visible player, not an installed YouTube app. An official, policy-compliant installed-app remote-start path on each target has not been established. The player has a minimum 200 by 200 pixel viewport and must obey provider policies. |

See [M3-DOC-003](audio-provider-feasibility-findings.md) for existing provider
policy, data-flow and background-playback restrictions. An installed app does
not imply control permissions, account eligibility or supported APIs. Video
may cover the timer or background El Chrono; app switching can trigger the
existing interruption policy. Timer visibility, timing continuity, safe
return, provider UI and behavior on failure require design and actual target
testing. No content scraping, provider-restriction bypass, silent playback
success, or unsupported system-volume promise is acceptable.

## Threat and failure scenarios

These are assessment inputs, not verified controls or a complete security
review. Link hazards and tests through the
[risk assessment](../safety/risk-assessment.md#v2-remote-control-risk-scenarios)
and [requirements matrix](../safety/requirements-traceability-matrix.md#proposed-v2-traceability).

| Scenario | Review and candidate safeguards |
|---|---|
| A patient or nearby attacker opens Settings, pairs an unauthorized phone, guesses a code, or impersonates a caregiver or display. | Define trusted enrollment, peer authentication, authorization, tamper-resistant credential storage and rate limiting according to the actual threat model. Confirm a caregiver's authority separately from proximity and labels; review shoulder-surfing and on-device bypass. |
| Discovery, QR information or a network is substituted; an attacker intercepts, modifies, repeats, delays or injects commands. | Bind pairing to the intended display; use mutually authenticated protected channels and reviewed replay/freshness protections. Discovery remains untrusted. Evaluate key rotation and transport downgrade; do not claim these safeguards implemented. |
| A phone is lost, replaced or shared, or a caregiver leaves; network partitions prevent revocation. | Define credential revocation, secure re-enrollment and lost-device recovery; address what happens while a display cannot receive a revocation. No unauthenticated recovery or silently queued sensitive action. |
| Several displays or caregivers are nearby; a name is ambiguous or concurrent commands conflict. | Confirm target identity without exposing patient information; establish conflict, concurrency, acknowledgement and stale-state behavior. A delivered command is not necessarily an applied or observed result. |
| Connection, permission, provider account, app, network or media request fails. | Surface failure or unknown state to the caregiver; avoid claiming success, replaying stale actions or changing timer state by accident. Specify local timer behavior independently of network and media availability. |
| External media, OS controls, physical buttons or a provider app expose controls or accounts, hide the timer, or cause a sudden sensory event. | Assess platform restrictions, visible timer states, transitions, volume and safe recovery with real devices and provider UX; do not claim kiosk containment. Patient volume control must remain accessible. |

## Decisions and release gates

Before v2 implementation or acceptance, appoint competent reviewers and decide
enrollment authority and physical-presence assumptions; recovery after lost
credentials; local/remote fallback; security properties and evidence;
cross-room range and network prerequisites; multiple caregivers and displays;
command timeout, expiry and conflict handling; timing/Settings transitions;
and media/timer visibility and interruptions. Define measurable targets with
the product owner and reviewers rather than inventing performance figures.
Conduct threat modeling, security testing, provider/legal and privacy review,
and caregiver/patient usability review against actual supported target pairs.

The proposed role and media concepts do not claim a changed intended purpose
or a qualification conclusion. Reassess actual intended use, functions,
claims, markets and privacy obligations against
[M1-DOC-003](../regulatory/qualification-and-classification.md),
[M1-DOC-005](../safety/software-safety-classification.md), and the
[applicability matrix](../governance/applicability-matrix.md) before affected
work. Escalate a conflict with the non-medical boundary before proceeding.

## Revision history

| Revision | Change |
|---|---|
| 0.1 | Record proposed v2 caregiver separation, transport and provider alternatives, trust boundaries, threat scenarios and evidence gaps without selecting or implementing a solution. |
