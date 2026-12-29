# VIROX FF

## Website preview
The root `index.html` is the mobile-first interactive VIROX FF website preview. It includes Home, Customize, VPN and Sound tabs; a local start/stop preview; floating in-page controls; shape/size/opacity and icon/color customization; and sound feedback.

### VPN profile setup
The VPN page accepts a user-supplied WireGuard `.conf` profile and locally checks for the required Interface/Peer, PrivateKey, Address, PublicKey and Endpoint fields. It does not upload the configuration or display the private key. India and Singapore profiles are tracked separately in the current page session.

**Important:** Profile validation is not a VPN connection. A browser page cannot create an Android device-wide VPN. The native Android app still needs Android `VpnService`, a WireGuard tunnel implementation, a reachable authorized server in each region, and secure key handling. No VPN server or credentials are included.

### Publish with GitHub Pages
1. Open repository **Settings**.
2. Select **Pages** under **Code and automation**.
3. Under Build and deployment, choose **Deploy from a branch**.
4. Select branch **main** and folder **/ (root)**, then press **Save**.
5. Open the URL shown in Settings → Pages after deployment completes.

## Android app roadmap
Website first, native Android app second. Login is intentionally postponed. Native work still required: Android project/build configuration, WireGuard tunnel integration, Android VPN permission flow, secure profile storage, server reachability checks, and device testing.

## Scope and limitations
The floating panel and its switches are in-page UI previews only. They do not control Free Fire, modify another app, inject code, bypass anti-cheat, or perform game actions. Ghost, Freeze and Teleport are preview labels only. The supplied DELAYX V2.0 APK's manifest declares an Android VPN service, but the inspection did not identify a verified upstream VPN endpoint or reusable server credentials. This project independently recreates general interface concepts and does not claim to recover the original source code.

## Original APK asset inventory
The supplied APK includes image assets, 15 sound files, fonts and native libraries. These are inventoried for reference; the binary media assets have not yet been committed into this website, so the current page does not claim to play the original APK sounds.
