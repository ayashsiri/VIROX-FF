# DELAYX V2.0 APK inspection notes for VIROX FF

## Confirmed from the supplied APK

- Package name: `com.ponie.delayx`
- VPN service class declared in the manifest: `com.ponie.delayx.MyVpnService`
- The manifest declares Android's `android.net.VpnService` binding permission and VPN service action.
- App strings include VPN state and service-related identifiers such as `isVpnRunning`, `vpnReady`, `checkVpnAndStart`, `localport`, `dstPort`, `srcPort`, `fromDatagramSocket`, `tagDatagramSocket`, and `sendGhostPacket`.
- Visible hard-coded web endpoints found in DEX strings:
  - `https://key-system.rexmodekey.workers.dev` (appears to be a key-system endpoint, not a verified VPN gateway)
  - `https://api.ipify.org` (public IP lookup endpoint)
  - `https://mjonaydyt.github.io/ninjapingupdate/steps.html` (web content/update page)
  - Telegram invite links.
- No verified public VPN gateway hostname/IP, WireGuard peer endpoint, OpenVPN profile, or server credentials were found in the APK's ordinary ZIP entries and printable DEX strings.

## Interpretation and limits

The manifest proves that the APK implements an Android VPN-service component. The strings suggest local socket/port handling and VPN state management. They do **not** establish the address of an upstream VPN server, the tunnel protocol, or a usable server configuration. The APK contains obfuscated/protected components, so string inspection alone cannot prove the complete network architecture.

Do not copy the key-system endpoint or IP-check endpoint into a VPN server field. They are not verified VPN servers.

## Assets inventoried

The APK includes branded image assets and 15 sound files under `assets/` and matching sound resources under `res/raw/`. Fonts and native libraries are also bundled. These files are available for reference during a lawful UI recreation, but the repository's website preview does not yet contain the original binary assets.

## VIROX FF implementation decision

- Keep the website honest: it can configure and explain VPN setup, but it cannot create an Android device-wide tunnel.
- Implement the real tunnel in the Android app using Android `VpnService` and a documented, authorized VPN protocol such as WireGuard.
- Add India and Singapore server choices only when each region has a real, reachable server and valid client configuration.
- Never display Connected unless the native tunnel is established and the peer handshake/traffic checks succeed.
- Do not implement game injection, anti-cheat bypass, or unauthorized game manipulation.

## What is still required for a real VPN

A server operator must provision a reachable VPN gateway and provide a client profile containing the peer public key, endpoint host/port, address, allowed IPs, and DNS settings. Private keys must remain secret. The supplied APK does not provide enough verified information to recreate its upstream VPN service.
