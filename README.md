# VIROX FF

## Website preview
The repository root `index.html` contains the first interactive VIROX FF website preview. It recreates the visible interface style from the supplied reference recordings: Home, Customize and Sound tabs, a Start/Stop preview state, an in-page floating control panel, shape/size/opacity controls, icon and colour selection, and sound-feedback controls.

### Publish with GitHub Pages
1. Open the repository **Settings**.
2. Select **Pages** under **Code and automation**.
3. Under **Build and deployment**, choose **Deploy from a branch**.
4. Select branch **main** and folder **/ (root)**, then press **Save**.
5. After GitHub Pages finishes deploying, open the URL shown in Settings → Pages.

## Android app project
The `app/` folder contains the separate native Android Java starter project. The website is being built first; the Android interface will follow after the website is reviewed.

## Scope and limitations
The floating panel on the website is an in-page UI preview. Its switches demonstrate interface state only; they do not control Free Fire, modify another app, or perform game actions. The original APK contains protected/obfuscated internals, so inaccessible functionality is not represented as recovered source code. Login is intentionally postponed.