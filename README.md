# VIROX FF

## Website preview
The repository root `index.html` contains the first interactive VIROX FF website preview. It includes Home, Customize, Sound and VPN setup tabs; a local Start/Stop preview state; an in-page floating control panel; shape/size/opacity controls; icon and colour selection; and sound-feedback controls.

### Publish with GitHub Pages
1. Open repository **Settings**.
2. Select **Pages** under **Code and automation**.
3. Under **Build and deployment**, choose **Deploy from a branch**.
4. Select branch **main** and folder **/ (root)**, then press **Save**.
5. Open the URL shown in Settings → Pages after deployment completes.

## Android app roadmap
The website is being built first; the native Android app will follow after the website UI is reviewed. Login is intentionally postponed.

## VPN requirements
The website cannot create an Android device-wide VPN tunnel. The VPN screen currently reports setup requirements and does not fake a connected state. A native Android implementation can use Android `VpnService` with an authorized VPN provider/server, but a real tunnel requires valid server configuration and credentials (for example, a WireGuard or OpenVPN profile). No server, credentials or private keys are bundled.

## Scope and limitations
The floating panel and its switches are an in-page UI preview only. They do not control Free Fire, modify another app, inject code, bypass anti-cheat, or perform game actions. Ghost, Freeze and Teleport are preview labels only. The original APK contains protected/obfuscated internals; this project independently recreates general interface concepts and does not claim to recover or copy its source code.
