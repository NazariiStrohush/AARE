# AARE, with the map across the whole screen

A fork of [prototux/AARE](https://github.com/prototux/AARE), the open-source replacement for the phone side of
Android Auto. It began with the tall 15.5" screen of a Ford F-150 Lightning, and works on any screen. It connects
and runs in that truck now.

> [!IMPORTANT]
> The code here on `main` has all the changes below, except one that says so. They are offered to AARE in
> [this pull request](https://github.com/prototux/AARE/pull/650), with every detail and measurement.
> The Obtainium button and the releases [further down](#aare) are AARE's own and don't have them.
>
> **[Download the app](https://github.com/NazariiStrohush/AARE/releases/latest)** and [install it on your phone, step by step](#install-it-on-your-phone). Any phone with
> Android 7 or newer, no root.

<img src="docs/screenshots/floating/tall.png" width="620" alt="The map across the whole screen, with weather, calendar and music on glass over it">

*All pictures are mockups with made-up data.*

**On this page:** [Looks](#looks) · [Waze, Google Maps, YouTube and other phone apps](#waze-google-maps-youtube-and-other-phone-apps) ·
[A keyboard for the car](#a-keyboard-for-the-car) · [Music and calls](#music-and-calls) ·
[The car and its battery](#the-car-and-its-battery) · [Speed](#speed) · [Connection](#connection) ·
[For developers](#for-developers) · **[Install it on your phone](#install-it-on-your-phone)** · [Not proven yet](#not-proven-yet) ·
[AARE's own README](#aare)

## What is new

### Looks

- **The map fills the screen** and the cards lie over it, at the side or along the bottom. Every style can do it.
- **Three new styles of glass:** Clear frost, Clear gradient and Color flow, in the accent color you choose. Color flow's
  colors drift like a lava lamp's while you are parked, and come to rest when nobody touches the screen. With music on, they go faster
  on each beat and slower where it is calm.
- **Cards fold with a swipe,** one by one or all at once, and two stay open side by side where they have the room.
- **A larger bar.** The phone's battery has its percent inside and is green while it charges. In Color flow a white disc
  means that something is on, and a button lights up under your finger.
- **The bar says which mobile network it is:** E, H+, 4G, 4G+ or 5G beside the signal, as it changes (Android 12 and later, every
  15 seconds before).
- **The bar's panel comes out from behind the bar,** and is never seen through. The whole status area opens it, not only the small
  bell, and the bell's number is no longer cut off.
- **Richer cards:** weather with a forecast, the next days of the calendar, and music with a large cover.
- **Now playing** has the cover on top and a progress bar as wide as the screen, which you can drag.
- **Messages** leave room for their text. A swipe hides one, and it stays unread. A reply arrives also when another message came while you
  wrote it.
- **A light follows your voice** while the assistant listens.
- **The older styles have it too:** with cards that stand apart, the map goes on between them and around them, clear and not blurred.
- **The handles that fold the cards can hide.** They show for a moment after a card folds or opens, and work all the time.
- **Easier to hit and to read:** small buttons take the touches of large ones, and small text is larger.

<img src="docs/screenshots/floating/folding.jpg" width="620" alt="Cards open and folded, at the side and at the bottom">

![Color flow in eight accent colors](docs/screenshots/floating/colors.jpg)

**Color flow with music** (turn the sound on). The strip under the car's screen shows the sound, and how fast the colors move, measured from the
picture. Filmed on the computer's head unit with a made-up tune. The map, the apps and the calendar are blurred.

https://github.com/user-attachments/assets/9237dac7-62c3-40f3-9c0f-80de9db2728d

<details>
<summary>More pictures: the other glass styles, now playing, messages, the assistant's light, and the styles that are no glass</summary>

![Clear frost and Clear gradient](docs/screenshots/floating/clear.jpg)
![Now playing, before and after](docs/screenshots/floating/playing.jpg)
![A message, before and after](docs/screenshots/floating/message.jpg)
![The microphone and the app grid on Color flow's bar, before and after](docs/screenshots/floating/bar-buttons.jpg)
![The light while the assistant listens](docs/screenshots/floating/listening.jpg)
![AARE, Android Auto, CarPlay, Material You, Frosted glass and Dark glass with the map across the screen](docs/screenshots/floating/themes.jpg)

</details>

### Waze, Google Maps, YouTube and other phone apps

These need [Shizuku](https://shizuku.rikka.app/) or root, like every phone app on AARE's car screen.

- **Waze is the map on the dashboard.** It keeps its route when it goes between the dashboard and the whole screen. Its buttons are no
  longer cut off at the edges.
- **Google Maps has its real Android Auto screen,** made for cars, without root and without the Xposed module. It fills the map's
  place, a card or the whole screen, and keeps its buttons out from under the cards. It takes the Android Auto app on the
  phone, updated at least once. That one may be disabled.
- **Smooth maps:** both are drawn with twice the pixels each way and averaged for the car's screen. Waze draws without
  antialiasing, so its roads had steps. You can turn it off.
- **Two fingers zoom the map.** Phone apps used to get only the first finger.
- **Waze no longer turns black** after a call, after the list of apps, or after a quick switch.
- **The map no longer flickers** when the cards fold or open.
- **No more standing still with the phone's screen off.** Waze could freeze for most of a second while you pulled up its search list
  ([measured](#speed)).
- **Home means home.** After a search in Waze the home button leaves it for good. Waze used to come right back.
- **A video and the map together:** either one is large, with the other on a card. A tap swaps them. The driving rules stay
  as they are: a video stops while you drive, unless you turn on Passenger mode.
- **Apps are whole again on the phone** after a drive, not stuck in the car's layout.

![The same made-up streets, drawn once and four times as fine](docs/screenshots/floating/smooth-maps.jpg)

*Drawn to show the difference, six times enlarged. It isn't a picture of Waze.*

![A video and the map together, on a tall and on a wide screen](docs/screenshots/floating/sharing.jpg)

### A keyboard for the car

Android hides every keyboard while the phone is locked, and on a drive it is. So the search in Waze did nothing. Now AARE brings its own.

- **It works everywhere you type:** Waze, Google Maps, YouTube and other phone apps, car apps, replies, the media search, the list of
  apps and web pages.
- **In your phone's languages,** changed with the globe key. There are 27 layouts, with accents behind a long press.
- **It fits every screen.** A low one goes without the row of digits, and on a wide one the keys stay near each other.
- **It knows the field:** Latin letters for an address or a password, a pad for numbers, and the right Enter key.
- **Your own keyboard is back** as soon as you type on the phone or leave the car.
- The driving rules stay as they are: no typing while you drive, unless you turn on Passenger mode.

<img src="docs/screenshots/floating/keyboard.jpg" width="620" alt="The keyboard in English, Ukrainian and German, for a phone number, and on a small and a wide screen">

### Music and calls

- **YouTube Music plays, without root.** The same way serves any other app that opens to Google's Android Auto only.
- **Like and dislike** on the music card, for players that take them.
- **Music is heard from the start of a drive.** Android 17 and Ford's SYNC 4 each had a way of keeping it silent.
- **It comes back by itself after a call.**
- **The next song comes in one step.** The card waits until it has the cover and the artist, so it no longer flickers.
- **Play starts the player** that the card names, also when Android had ended it. A press that YouTube Music takes and then
  forgets is made again.
- **The voice button** also opens assistants such as ChatGPT.

![The wide music card, before and after](docs/screenshots/floating/player.jpg)

### The car and its battery

- **A car info card** shows what the car sends, and you choose what and in which order: charge, range, energy left, power,
  consumption, temperatures, tyres, doors and more. It waits for a car that doesn't know its battery's level yet, instead of
  showing 0%. Folded, it shows only the values that fit whole.
- **A control panel behind the bell,** with a tab of buttons you choose (for the car, the phone, AARE and the home) and one of
  notifications.
- **Warm up battery** tells an electric car that a fast charger is the next stop, as Google Maps does. The bar shows that it
  is on. See [Not proven yet](#not-proven-yet).
- **The car battery's temperature** can take the clock's place in the bar, for cars that send it.
- **A recording of all that the car sends,** if you turn it on. It stays on the phone.

<img src="docs/screenshots/floating/car-info.jpg" width="620" alt="The car info card">

<img src="docs/screenshots/floating/panel.jpg" width="620" alt="The control panel">

### Speed

Measured on a Pixel 9 Pro XL with Waze moving on the car's screen and the phone's screen at 120 Hz. AARE used to draw as often
as the phone does, for a car that shows 60 frames a second at most.

| | Before | Now |
|---|---|---|
| Frames drawn per second | ~124 | ~64 |
| AARE's CPU (100% is one core) | 117% | 79–93% |
| Its CPU while the car shows its own screen, such as the reversing camera | 49% | 7% |
| Data for each frame, at the same bit rate | half | all, so small text is sharper |
| Size of the release APK | 22 MB | 7 MB |

With a video beside the map the car gets 60 frames a second on average, and 59 in the worst second of a 31 second run.

**Waze used to stumble while the phone's screen was off.** Android then makes up the signal that tells an app when to draw, and Waze missed a part of those.
Your finger moved on, the list stood still, and then it jumped. AARE has Android take the real signal again now. The same drags as in the truck,
played back on the computer's head unit:

| Pulling up Waze's search list, with the phone's screen off | Before | Now |
|---|---|---|
| Pictures a second | 50–51 | 60 |
| Jumps of 60 pixels or more, in 13 drags | 8 | 0 |
| Longest standstill in the middle of a pull, in 3 even ones | 0.77 s | 0.07 s |

**Left alone,** Color flow's colors were all there was to draw. They rest now, 20 seconds after the last touch. AARE, the map app and
Android's part in it, with the phone's screen off (100% is one core):

| On the car's screen | CPU before | CPU now | Frames sent per second |
|---|---|---|---|
| The list of apps | 151% | 78% | 40 → 3 |
| Google Maps, standing | 122% | 75% | 31 → 10 |
| Waze, standing | 141% | 120% | 33 → 22 |

**The newest round made it lighter again.** Averages of three runs before and four after, with Waze on the simulated F-150
Lightning. "Before" is AARE as an update used to leave it, not compiled yet.

| | Map standing still | Dragging the map |
|---|---|---|
| AARE's CPU, in million cycles a second | 545 → 503 (−8%) | 1,011 → 902 (−11%) |
| The part of it that draws | 183 → 154 (−16%) | 366 → 300 (−18%) |
| Graphics chip | 137 → 126 mW (−8%) | 273 → 234 mW (−14%) |
| The whole phone | 1,970 → 1,804 mW (−8%) | 2,430 → 2,312 mW (−5%) |

- **Less to draw:** only the part of the map under the glass is blurred, not the whole screen. The bar and the cards are drawn once, and not
  again with every frame of the map.
- **Fast right after an update:** Android compiles an app that doesn't come from Google Play some night on the charger, and the first drives until
  then were the slowest. With Shizuku, AARE has it done as soon as it is updated, in 3.5 seconds. In 48 changes of the screen, 5 frames took longer
  than 32 ms then, and 21 without it.

**Moving to the music costs nothing that can be measured.** The beat only changes how far Color flow's colors go in a frame that is drawn anyway,
and music never keeps them awake. With a drum at 120 a minute playing, averages of three sessions without it and four with it:

| Without → with | Over Waze's map | The list of apps, just touched |
|---|---|---|
| Frames sent per second | 30 → 30 | 30 → 30 |
| AARE's CPU, in million cycles a second | 550 → 542 | 526 → 540 |
| Graphics chip | 123 → 124 mW | 92 → 95 mW |
| The whole phone, without its cellular modem | 1,245 → 1,261 mW | 1,223 → 1,250 mW |

The differences are smaller than those between two sessions of the same version.

**An open search field costs half.** Its text cursor used to fade in and out, and the whole screen was drawn 60 times a second for it. It blinks now:
32 frames a second instead of 59, and 13 instead of 58 when you leave it alone.

**Smooth maps cost a little:** while you drag the map, the phone's graphics chip takes 269 mW instead of 171 with Waze, and 191 instead of
142 with Google Maps. The CPU does as much as before, and Waze stays at 60 frames a second.

### Connection

- **A cable that stalls for a moment** no longer leaves the car's picture and sound behind. What had piled up all had to go through first.
- **Wireless connects sooner** after the car starts, and isn't given up after one failure with a car it was connected to before.
- **A car's Wi-Fi that comes up late is joined sooner.** The truck's comes a few seconds after its Bluetooth. Android looks for it once, and with the
  phone's screen off not again for about 20 seconds. AARE now looks too, and asks Android again as soon as the Wi-Fi is there: on an emulator,
  with a Wi-Fi that came 5 seconds late, it was joined after 10 seconds instead of 25. This is for a car it was connected to before.
  <br>*So far only on the [`ford-lightning-screen`](https://github.com/NazariiStrohush/AARE/tree/ford-lightning-screen) branch, not on `main` or in the download.*
- **Away from a car that is still on,** AARE waits until the phone is back, instead of connecting and breaking over and over.
  With the phone's Wi-Fi off it waits too, and connects as soon as you turn it on.
- **AARE no longer stops responding** when a music player goes away at a bad moment.
- **The picture is sharp again sooner** after a jam on the link: after about 50 seconds instead of more than three minutes.
- **Get back to 4G sooner** (off by default; Android 12 and later, with Shizuku or root). When the phone is stuck on 2G or has no
  service, AARE turns "Allow 2G" off for a few seconds, so the phone looks for a better network. It can't be called on 2G
  meanwhile, and it never does this during a call.
- **Nothing runs on after a drive.** AARE's helper for the sound was still there two days later, with the code from before the last updates.
- **The connection log tells more** when a connection fails: how long ago the car last asked for a sign of life, and how fast the phone answered.

### For developers

- The desktop head unit can be the Ford: `--car ford-15.5`, with its slow restart of music (`--slow-restart`) and a battery that
  takes its time to be known (`--electric --battery-after`).
- It swipes, drags, pinches and films by script, plays back the touches of a drive that the app recorded, plays a WAV file as the car's microphone, and records what the phone sends.
- The connection log tells which app plays and whether it is heard, without titles, and which video sizes the car offers.
- Why things are as they are, with the measurements:
  [docs/decisions.md](docs/decisions.md).

## Install it on your phone

<a id="get-this-version"></a>

It runs on Android 7 and newer, without root, and nothing on the phone is erased. You don't need a computer.

1. [Download the app](#1-download-the-app)
2. [Put it on the phone](#2-put-it-on-the-phone)
3. [Set it up](#3-set-it-up)
4. [Waze, Google Maps and YouTube](#4-waze-google-maps-and-youtube)
5. [Connect to the car](#5-connect-to-the-car)

Then: [updates](#updates) · [back to Google's Android Auto](#back-to-googles-android-auto) · [when something doesn't work](#when-something-doesnt-work) ·
[build it yourself](#build-it-yourself)

> [!NOTE]
> This version was driven with one phone, on Android 17, over USB in a Ford F-150 Lightning. For other phones, the steps come from the
> code and from the guides of AARE, Shizuku and the phone makers. AARE's
> [list of tested cars](https://github.com/prototux/AARE/wiki/Tested-head-units) shows how the original does in others.

**What your phone can do with it**

| Android | What works |
|---|---|
| 7 to 9 | Navigation apps such as CoMaps and OsmAnd, music apps, messages. The sound goes over the car's Bluetooth |
| 10 and 11 | Also the phone's sound through AARE, with Android's screen-capture permission |
| 12 | Also, with [Shizuku](https://shizuku.rikka.app/): Waze, Google Maps, YouTube and other phone apps, and directions on their own channel |
| 13 and newer | Also the clear glass and the drifting colors of the new styles, as in the pictures |

### 1. Download the app

Open the **[latest release](https://github.com/NazariiStrohush/AARE/releases/latest)** on the phone and download the file that ends in `.apk`, about 7 MB. The other files there are for a computer.

It is signed with this fork's own key. `apksigner verify --print-certs` shows this SHA-256 digest:
`e801cea7cd6ac2bf817a325a21fb79a3a895241d411320ee05a14605aee5c23c`

### 2. Put it on the phone

> [!IMPORTANT]
> Do you have AARE from its own releases, or one that you built? It is signed with another key. Save its settings first (*Advanced > Settings backup > Export…*), uninstall
> it, and load them back afterwards. The certificate, the cars you trust and Passenger mode aren't in that file.

**As a file:** open the downloaded `.apk` on the phone. Android asks once to let the browser or the file manager install unknown apps. Play Protect may warn
about an app it doesn't know.

**With a cable,** if the phone refuses the file. Android puts fewer obstacles in this way:

1. On the phone, open *Settings > About phone* and tap *Build number* seven times. On a Samsung it is in *About phone > Software information*.
2. Turn on *USB debugging* in *Developer options* (on a Pixel in *Settings > System*).
3. Get Google's [platform tools](https://developer.android.com/tools/releases/platform-tools) for the computer and unzip them.
4. Connect the phone to the computer and accept the question on its screen.
5. Open a terminal in the unzipped folder and type this, with the path of the file you downloaded:

   ```sh
   ./adb install -r path/to/the/downloaded.apk
   ```

   In PowerShell on Windows it starts with `.\adb.exe`.

If `adb devices` doesn't list the phone, Windows may need [the phone maker's USB driver](https://developer.android.com/studio/run/oem-usb), and Linux
[a rule for USB](https://developer.android.com/studio/run/device).

**On some phones, do this first:**

| Phone | What to change |
|---|---|
| Samsung | Turn off *Settings > Security and privacy > Auto Blocker*. It [stops apps from files and commands over USB](https://www.samsung.com/us/support/answer/ANS10003636/). You can turn it on again when you are done; turn it off for each update |
| Xiaomi, Redmi, POCO | In *Developer options*, also turn on *USB debugging (Security settings)*. If Shizuku can't be paired, set the notification shade to the *Android* style |
| OPPO, OnePlus | In *Developer options*, turn off *Permission monitoring* |
| Huawei | In *Developer options*, turn on *Allow ADB debugging options in "Charge only" mode* |

The last three are [Shizuku's advice](https://shizuku.rikka.app/guide/setup/), for step 4.

**Google's new rule for app developers.** In 2027 Google starts to limit apps from developers it hasn't verified, worldwide. Installing with a cable, as above,
[stays free of it](https://developer.android.com/developer-verification/guides/faq). For a file, Android will have a one-time switch with a day's wait.

### 3. Set it up

Do this at home. You don't need the car yet.

1. Open AARE and go through **Finish setting up**: *Permissions*, *Notification access* and *Car audio*. Notification access brings the messages, the next turn
   and what is playing.
   <br>Does Android call it a *restricted setting*? That happens from Android 13 on, with an app from a file. Open *Settings > Apps > AARE*, tap ⋮ and
   *Allow restricted settings*, then try again.
2. **Get the certificate:** *Advanced > Phone certificates > Download certificate*. Most cars, Ford's SYNC 4 among them, only accept a phone that shows
   the one of Google's Android Auto. AARE takes it from [a project that extracts it](https://github.com/iscle/android-auto-certificates).
3. **Choose the look:** *Car screen > Look*. For the pictures on this page, take the theme *Color flow* and the layout *Over map: bottom*, or *Over map: side*
   on a wide screen.
4. Tap **Preview car screen** to see it on the phone.

### 4. Waze, Google Maps and YouTube

These need Android 12 and [Shizuku](https://shizuku.rikka.app/download/), a free app that gives others the rights of a USB cable, without root. Without it you
still have navigation apps such as CoMaps and OsmAnd, and the next turn of Google Maps and Waze.

**Start Shizuku**

1. Install it from [its download page](https://shizuku.rikka.app/download/) and join a Wi-Fi network.
2. Turn on *Wireless debugging* in *Developer options*. No such options yet? Tap *Build number* seven times, as in [step 2](#2-put-it-on-the-phone).
3. In Shizuku, choose *Pairing*. In *Wireless debugging*, tap *Pair device with pairing code*, and type the code into Shizuku's notification. This is only needed once.
4. Tap *Start* in Shizuku.

**It has to be started again each time the phone restarts.** From Android 13 on, Shizuku 13.6 can
[do that by itself](https://github.com/RikkaApps/Shizuku/releases/tag/v13.6.0) on a Wi-Fi you trust.

**Then, in AARE**

1. In *Car audio*, allow Shizuku. Music and directions now go to the car separately, and the phone stays quiet.
2. Open **Apps > Apps on the car screen (advanced)** and turn on *Launch phone apps on the car screen*.
3. Turn on the apps you want. For **Waze**, set *While driving* to *Navigation*: it becomes the map behind the cards.
4. **Google Maps** is in the car by itself, with its own Android Auto screen. Don't turn it on in the list above, or you get the phone's app. It needs the
   *Android Auto* app on the phone, updated at least once in the Play Store.
5. **YouTube Music** doesn't need to be in that list. It plays with the notification access from step 3.

### 5. Connect to the car

Try it **parked** the first time.

1. **Keep Google's Android Auto from taking the car.** With Shizuku: *Connection > Google's Android Auto > Stop Android Auto taking the car*. Nothing is
   uninstalled, and the same place turns it on again. Without Shizuku, Android asks which app to use when you plug in: choose *AARE* and *Always*.
2. **With a cable:** plug the phone into the car's USB port for Android Auto, with a cable that carries data.
   <br>**Wireless:** pair the phone with the car over Bluetooth, and leave *Connection > Wireless* on. Android 17 also needs the *Local network* permission, which is part of
   *Permissions*.
3. The first time over USB, AARE asks whether to trust the car. Tap **Trust** in the notification, or *Trust this head unit* in AARE, then
   unplug the phone and plug it in again.
4. The car's screen shows AARE. If it doesn't, look [below](#when-something-doesnt-work).

The screen follows Android Auto's driving rules: no typing and no video while the car moves. *Passenger mode* lifts them, for a passenger only. The driver must not use the screen.

### Updates

Download the newer file from the [releases](https://github.com/NazariiStrohush/AARE/releases) and open it. Your settings stay. [Obtainium](https://obtainium.imranr.dev/) can tell you about new ones: add
`https://github.com/NazariiStrohush/AARE` there.

### Back to Google's Android Auto

Choose *Connection > Google's Android Auto > Enable Android Auto again*, if you had stopped it, and uninstall AARE. **In this order:** without AARE, that button is gone.
The car then finds Android Auto as before.

### When something doesn't work

| What you see | What to do |
|---|---|
| *App not installed*, or `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | An AARE with another key is installed. Save its settings and uninstall it |
| The phone refuses the file | See the table of phones in step 2, or use a cable |
| The car refuses the phone, or the log says *status -3* | Download the certificate (step 3), then connect again |
| The car opens Google's Android Auto | Step 5, number 1 |
| The car shows AARE's icon and a black screen | Fill in *Connection > Phone Bluetooth address* |
| No sound in the car | *Car audio* shows what is missing. Most often, Shizuku wasn't started after a restart |
| Waze or YouTube says *no root or Shizuku* | Start Shizuku |
| Google Maps isn't in the car's list | Update *Android Auto* in the Play Store, and start Shizuku |
| `SDK location not found`, while building | `ANDROID_HOME` isn't set in this terminal |
| `No JDK 17-21 found`, while building | Install JDK 21. The one in Android Studio may be too new |
| Wireless doesn't connect with a VPN on | Leave AARE out of the VPN ([how](https://github.com/prototux/AARE/wiki/Troubleshooting#vpn)) |

More is in AARE's [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting) and [Car audio](https://github.com/prototux/AARE/wiki/Car-audio) pages. *Advanced >
Connection log* tells what happened. Read it before you post it. If you ask on AARE's
[Discord server](https://discord.gg/FHVPUWHU6E), say that you use this fork.

### Build it yourself

You don't need this to use the app.

#### Get the tools

You need a Mac, a Windows PC or a Linux computer with these three:

- **[Git](https://git-scm.com/downloads)**
- **JDK 21**, for example [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21). Versions 17 to 21 work. The one inside the
  latest Android Studio is too new. On Windows, let the installer set `JAVA_HOME`.
- **[Android Studio](https://developer.android.com/studio)**, for the Android SDK. Open it once and let it finish its setup. Then install
  *Android 17 (API level 37)* in *Settings > Languages & Frameworks > Android SDK*.

#### Build the app

**On a Mac or Linux,** in a terminal:

```sh
git clone https://github.com/NazariiStrohush/AARE.git
cd AARE

export ANDROID_HOME="$HOME/Library/Android/sdk"      # on Linux: "$HOME/Android/Sdk"
./build.sh                                           # a first build, which also makes your signing key

export AARE_KEYSTORE="$HOME/.android/debug.keystore" AARE_KEYSTORE_PASSWORD=android
export AARE_KEY_ALIAS=androiddebugkey AARE_KEY_PASSWORD=android
./build.sh :app:assembleRelease                      # the fast build, for your phone
```

**On Windows,** in PowerShell (not tried yet):

```powershell
git clone https://github.com/NazariiStrohush/AARE.git
cd AARE

$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat :app:assembleDebug

$env:AARE_KEYSTORE = "$env:USERPROFILE\.android\debug.keystore"; $env:AARE_KEYSTORE_PASSWORD = "android"
$env:AARE_KEY_ALIAS = "androiddebugkey"; $env:AARE_KEY_PASSWORD = "android"
.\gradlew.bat :app:assembleRelease
```

The app is now `app/build/outputs/apk/release/app-release.apk`, about 7 MB. Install it as in [step 2](#2-put-it-on-the-phone). For a newer version, run `git pull` in
the `AARE` folder and the same commands again, without `git clone`.

Keep the file `debug.keystore` in the `.android` folder of your home folder. Android only takes an update that is signed with the same key.

The app that you build may tell you about a new release. That is the original, without the changes on this page, and Android won't install it over this version. You can
turn the notice off in *Connection > Check for updates*.

#### No tools? Let GitHub build it

This needs a free GitHub account and nothing on the computer. The original AARE is built this way for every change, in about 6 minutes. Nobody has
tried it with a copy of this version yet.

1. Press **Fork** at the top of this page. You get your own copy.
2. Open the **Actions** tab of your copy and turn the workflows on. GitHub keeps them off in a new copy.
3. Change something small on the `main` branch, such as a word in `README.md`, and commit it. That starts the build.
4. When the **CI** run in *Actions* is green, open it and download **aare-debug-apk** at the bottom. Unzip it: `app-debug.apk` is the app.

This is a debug build. It is slower than the numbers above, and each one is signed with a new key. Before you install a newer one, save your
settings (*Advanced > Settings backup > Export…*) and uninstall the old one.

## Not proven yet

- Whether **Warm up battery** really warms one. Its messages match those of Google Maps, but the truck doesn't say what it does.
- The F-150 Lightning **doesn't give its battery's temperature**, not even when asked, so the card and the bar can't show it there.
- **Google Maps' own screen, the keyboard and smooth maps** were tested with the computer's head unit, set up as the
  F-150 Lightning. They aren't confirmed in the truck yet.
- **Connecting sooner, the song in one step and the sharp picture** are checked by unit tests. In the truck, only the earlier second
  try after it hung up Bluetooth has been seen so far.
- **Joining a late Wi-Fi sooner** was measured on an emulator. It hasn't been in the truck yet.
- **Get back to 4G sooner** was tried on the phone, held on 2G on purpose, and not yet where the truck lost 4G.
- **Waiting for the phone to be back at the car** hasn't been through a whole reconnect in the truck: the look for the car's
  Wi-Fi was tried on the phone. The wait for the phone's Wi-Fi is checked by a unit test only.
- **Waze with the phone's screen off** runs smoothly on the computer's head unit, with touches recorded in the truck. The fix hasn't been in the truck yet.
- **Moving to the music** was tried on the computer's head unit, with a drum and one short piece of music. It hasn't been in the truck, or tried with
  a streaming app yet.
- **A stalled cable** was only tested on the computer. The truck's USB connection dropped a few times, and why isn't known yet.
- While **Google Maps** guides on its own screen, its next turn isn't shown over other apps or in the car's cluster, and it doesn't know the
  battery's charge.
- **The keyboard** can't type Japanese, Chinese or Korean.
- **Zooming with two fingers** works on the computer's head unit. The truck does send both fingers, but how the
  map followed there isn't known yet.
- It was tried in **one car and with one phone** (Android 17). The pull request lists what was tested, and how.

---

# AARE

[<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="54">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/prototux/AARE)
[<img src="https://img.shields.io/badge/Discord-join%20the%20server-5865F2?logo=discord&logoColor=white&style=for-the-badge" alt="Join the Discord server" height="40">](https://discord.gg/FHVPUWHU6E)

**Android Auto, without Google.** AARE is an open-source replacement for the phone side of
Android Auto. Plug your phone into the car, or connect wirelessly, and get your navigation, music,
messages and voice assistant on the car's screen, with the apps *you* choose. No Google Play
Services, no account.

![The car screen: CoMaps guiding, the music, and the bar along the bottom](docs/screenshots/main.png)

## Highlights

**Your apps on the car screen**

- **Open navigation apps:** CoMaps, Organic Maps, OsmAnd and any app built with the AndroidX Car
  App Library, F-Droid builds included.
- **Any music app:** Tempus (Subsonic/Navidrome), podcasts, radio, local players: anything with a
  media library. Browse, search, see what's playing.
- **Messages, hands-free:** WhatsApp, Signal, SMS and other messaging apps, read aloud, marked as
  read, answered with the car keyboard when parked.
- **Your voice assistant:** the steering-wheel button opens the phone's assistant. Car-aware ones
  like [Lapin](https://github.com/prototux/lapin) answer over the map, hear the car's microphone
  and can drive the car screen: *"take me to the nearest charger"*, *"read my messages"*.
- **Google Maps and Waze directions:** their next turn shows on the dashboard and on the car's
  instrument cluster. With Shizuku or root, Google Maps runs in the car with its own Android Auto
  screen (that takes the Android Auto app on the phone; it may be disabled). On a rooted phone, an
  optional module even runs Waze, Spotify and the other apps Google locks to Android Auto.
- **Calls:** incoming calls over any screen, recent calls, favourites and a keypad, through the
  car's Bluetooth.
- **A keyboard made for the car:** in the search of Google Maps and Waze, in phone apps, web pages and
  replies, also while the phone is locked. It has your phone's languages, and fits every screen.
- **Smooth maps:** Waze and Google Maps are drawn finer than the car's screen, so roads have clean
  edges instead of steps.
- **And more, when parked:** the phone's own screen in the car, a web browser, ordinary phone apps
  (with root or Shizuku), and the car's live data (speed, fuel, temperatures…).

**Looks the way you want**

- **Eight styles:** AARE, Android Auto, Android Auto (2019), CarPlay, Material You, High contrast,
  Night and Retro, with an accent colour of your choice ([see them below](https://github.com/prototux/AARE/wiki/Using-AARE#styles)).
- **Your dashboard:** map, music, next calendar event, latest notification and weather, shown,
  hidden and ordered as you like, over a wallpaper or your own photo.
- **Your own cards:** clocks and gauges drawn like smartwatch faces, from
  [JSON files](docs/custom-cards.md).
- **Every screen:** wide, ultra-wide (1920x720 and up) and portrait head units, day and night
  colours from the car, and video on the instrument cluster.

**Made for driving**

- Android Auto's driving restrictions, with a **passenger mode** to lift them.
- Touch, **rotary controllers** and the steering-wheel keys (voice, media, home, back).
- The **car's GPS** for your navigation apps, and Do Not Disturb with an automatic reply while
  you drive.

**Private and open**

- No Google services and no tracking. The only connections AARE makes itself: the weather
  ([Open-Meteo](https://open-meteo.com/), approximate position) and the update check (GitHub), both
  can be turned off, and the certificate download you ask for (or turn on to keep it up to date).
- GPL-3.0, in 20 languages.

## Documentation

The long guides are on the [wiki](https://github.com/prototux/AARE/wiki/Home):

- [Tested head units](https://github.com/prototux/AARE/wiki/Tested-head-units): the cars people tried AARE in, and how it went.
- [AA key extraction](https://github.com/prototux/AARE/wiki/AA-key-extraction): getting Android Auto's certificate for head units that need it.
- [Using AARE](https://github.com/prototux/AARE/wiki/Using-AARE): the car screen, the styles and the voice assistant.
- [Apps](https://github.com/prototux/AARE/wiki/Apps): which apps appear, the phone screen, the browser and car data, and apps Google locks.
- [Car audio](https://github.com/prototux/AARE/wiki/Car-audio): how the phone's sound gets to the car.
- [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting): when something's off, VPNs, and living next to Google's Android Auto.
- [Developers](https://github.com/prototux/AARE/wiki/Developers): status, the desktop head unit, car tools, building and the code layout.

## Will it work in my car?

> [!NOTE]
> **AARE has been tried in 78 cars so far** ([the list](https://github.com/prototux/AARE/wiki/Tested-head-units)): 32 work, 24
> work with issues and 22 don't work yet. Most factory head units only accept Android Auto's
> own certificate: AARE downloads it with one tap ([AA key extraction](https://github.com/prototux/AARE/wiki/AA-key-extraction)).
> Every car is a bit different, so try it **parked** first, and please
> [report your car](https://github.com/prototux/AARE/issues/new/choose), whether it works or not.

**Contents:** [Getting started](#getting-started) · [Using AARE](#using-aare) ·
[Apps](#apps) · [Car audio](#car-audio) · [Compatibility](#compatibility) ·
[For developers](#for-developers) · [Thanks](#thanks)

## Getting started

### What you need

- A phone with **Android 7** or newer; some features need Android 8 or newer, and AARE shows a
  one-time notice of what's limited when it's running on Android 7.

  | Feature | Needs |
  |---|---|
  | Connection notifications in their own channel (so they can be muted separately) | Android 8 |
  | Car audio by screen capture | Android 10 (on Android 8 and 9: the privileged install, or the car's Bluetooth) |
  | Car audio through Shizuku | Android 12 |
  | Car audio through root (su) | Android 12 |
  | WPA3-only car Wi-Fi (wireless) | Android 10 (WPA2 and WPA2/WPA3 work from Android 8) |
  | Signal bars on the car screen | Android 9 |
  | Hanging up or declining from the car | Android 9 |

  Car audio by screen capture asks for Android's consent again after every restart or update.
  Optional: run `adb shell appops set net.prototux.aare PROJECT_MEDIA allow` once from a computer,
  and Android gives it without asking; AARE then takes it back by itself. The Car audio page shows
  the same tip until it's set.

  On Android 17, wireless head units and the head unit server's network mode also need the
  *Local network* permission (asked during setup): without it, Android silently drops the
  connection to the head unit.

- A car with Android Auto (USB or wireless), or a computer to run the
  [desktop head unit](https://github.com/prototux/AARE/wiki/Developers#testing-without-a-car-the-desktop-head-unit).

### Install

Download `aare-<version>.apk` from the [releases](https://github.com/prototux/AARE/releases) and
open it on the phone (or `adb install -r aare-<version>.apk`), or get it with
[Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/prototux/AARE)
to stay up to date. AARE also tells you on its home screen when a new release is out. Each release
also has the Magisk module (rooted phones, see [Car audio](https://github.com/prototux/AARE/wiki/Car-audio); deprecated, removed in the
next release) and the desktop head unit.

Releases are signed with AARE's release key, SHA-256
`63:EF:0D:E1:DB:2C:09:BB:7F:B2:5C:E7:EA:4A:DC:35:38:AF:42:3B:88:52:78:B5:9D:F2:88:9C:7F:18:28:6F`.
Builds you make yourself are signed with your own debug key, so switching between the two needs
an uninstall first.

### Set up and connect

1. Open AARE and go through *Finish setting up*: permissions, notification access (for
   messages, directions from Google Maps and Waze, and what's playing) and
   [car audio](https://github.com/prototux/AARE/wiki/Car-audio).
2. Have a look at the settings pages (car screen, apps, voice assistant, messages, car audio,
   connection). They mirror Android Auto's.
3. Plug the phone into the car's Android Auto USB port. For wireless, pair it with the car over
   Bluetooth first. If Google's Android Auto is installed too, Android asks which app to use:
   choose AARE and *Always*.
4. The first time, AARE asks you to **Trust** the car's certificate (a notification, or AARE's
   home screen). Tap it and connect again.
5. To try it without a car, tap **Preview car screen**: it shows the car screen on the phone, with
   the same apps.

### AA key extraction

The steps are on the wiki: [AA key extraction](https://github.com/prototux/AARE/wiki/AA-key-extraction).

## Using AARE

The car screen, the styles and the voice assistant are on the wiki: [Using AARE](https://github.com/prototux/AARE/wiki/Using-AARE).

### The car screen

On the wiki: [Using AARE](https://github.com/prototux/AARE/wiki/Using-AARE#the-car-screen).

### Styles

On the wiki: [Using AARE](https://github.com/prototux/AARE/wiki/Using-AARE#styles).

### Voice assistant

On the wiki: [Using AARE](https://github.com/prototux/AARE/wiki/Using-AARE#voice-assistant).

## Apps

Which apps appear, the phone screen, the browser and car data are on the wiki: [Apps](https://github.com/prototux/AARE/wiki/Apps).

### Which apps appear

On the wiki: [Apps](https://github.com/prototux/AARE/wiki/Apps#which-apps-appear).

### Phone screen, browser, phone apps and car data

On the wiki: [Apps](https://github.com/prototux/AARE/wiki/Apps#phone-screen-browser-phone-apps-and-car-data).

### Running the apps Google locks to Android Auto (rooted phones)

On the wiki: [Apps](https://github.com/prototux/AARE/wiki/Apps#running-the-apps-google-locks-to-android-auto-rooted-phones).

## Car audio

How the phone's sound gets to the car is on the wiki: [Car audio](https://github.com/prototux/AARE/wiki/Car-audio).

## Compatibility

Cars and troubleshooting are on the wiki: [Tested head units](https://github.com/prototux/AARE/wiki/Tested-head-units) and [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting).

### Tested on real head units

The list of cars people tried AARE in is on the wiki: [Tested head units](https://github.com/prototux/AARE/wiki/Tested-head-units).

### When something's off

On the wiki: [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting#when-somethings-off).

### VPN

On the wiki: [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting#vpn).

### Coexisting with Google's Android Auto

On the wiki: [Troubleshooting](https://github.com/prototux/AARE/wiki/Troubleshooting#coexisting-with-googles-android-auto).

## For developers

Status, the desktop head unit, car tools, building and the code layout are on the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers).

### Status

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#status).

### Testing without a car: the desktop head unit

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#testing-without-a-car-the-desktop-head-unit).

### Car tools for assistants

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#car-tools-for-assistants).

### Car apps that only trust Google

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#car-apps-that-only-trust-google).

### Building

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#building).

### Layout

On the wiki: [Developers](https://github.com/prototux/AARE/wiki/Developers#layout).

### Contributing

Bug reports and pull requests are welcome; development is also discussed on the
[Discord server](https://discord.gg/FHVPUWHU6E). Reports from real cars are the most useful: say which
head unit (make, model, year, or the open-source software it runs), USB or wireless, and attach
AARE's connection log (*Advanced > Verbose protocol log*), or `adb logcat` output around the
connection (`adb logcat | grep -i aare`).

Without adb, turn on *Developer mode* in *Advanced*: AARE then copies what it logs to text
files in `Android/data/net.prototux.aare/files/debug` (Android 11 and later; on Android 8-10 in its
private storage), which *Save developer log* exports. *Hide personal data* (on by default) masks the
addresses, network and device names it recognises, but read the file before attaching it. Turning
developer mode off deletes the files.

Before sending a pull request, run `./build.sh :aap:test` and build the app.

Every car-screen control must be reachable, highlighted and usable by a knob or D-pad, not just by
touch (`Modifier.carClickable` in `ui/car/CarFocus.kt`); a gesture (drag, swipe) needs a key path
too, or stays touch-only with a reason in `CarScreenReachabilityCheckTest`'s allowlist.

## Thanks

### Most valuable contributors

[@dustfeather](https://github.com/dustfeather) did a security review of AARE and fixed what it found. They also made the first test of AARE in a real car.

- the protocol: the handshake order enforced, fragment reassembly capped;
- trust: new or changed head unit certificates need your approval, and the developer head unit server is reachable through adb only unless you open it to the network;
- car apps: the microphone, location and calls need the app's own permission or your action, and artwork and notification images only load from the app that supplied them;
- wireless: open Wi-Fi refused, and the local network permission Android 17 needs;
- the phone screen off by default and paused while the phone is locked;
- GitHub Actions pinned to commits, and Dependabot.

[@HyperCriSiS](https://github.com/HyperCriSiS) ported their fork into AARE and kept fixing it:

- 1.5.0: the fork's fixes: the certificate kept and the Trust button that stays after a dropped link, car apps' permission prompts, navigation apps out of the messaging list, the map card clear of its buttons, and white app icons that stay visible on light themes;
- 1.6.0: the fork's features: settings backup, the car rail's own apps and compact size, the calendar agenda, split screen, video from media apps, the assistant on the car screen and its car links;
- their own fixes: Shizuku audio priority, car keys in the connection log, Recents after a phone app, a fresh USB link replacing a stale retry, and the screen-capture consent kept.

[@JVKeller](https://github.com/JVKeller) brought many features and fixes, by area:

- dashboard: saved layouts per head unit with an editor on the car and on the phone, a gap, border, corner and colour per layout and per card, trip, clock, phone, speed, car health, music queue and visualizer cards, and a tabbed phone editor;
- knob and D-pad: focus areas, a cursor on touch-only screens, panning the map, the music app and its progress bar, the focus glow, the Mazda command-knob focus, and the knob/D-pad check (#320);
- car audio: a stalled Wi-Fi link delays the music instead of cutting it, music back after voice typing and after a recording, asking again when the car refuses the music, and the screen-capture consent that lasts;
- video and cars: the black screen after connecting, videos on the car screen without root, Jellyfin Live TV, a spectrum visualizer;
- calls, messages and voice: the call moves to hands-free at once, the wheel button answers, Mark as read, navigation voice without root;
- tip: the screen-capture appops grant.

### Code and docs

- [@s-ratashnyuk](https://github.com/s-ratashnyuk): zero-panel touch mapping, the map pinch gesture, standalone apps during screen sleep, hiding the car screen bar
- [@jameswynn](https://github.com/jameswynn): a copyable connection log, and the Ford Mustang Mach-E fixes: zero-omitting head units, two media and guidance channels, touch in visible pixels, the wireless Bluetooth wait
- [@pafolol](https://github.com/pafolol): the Samsung USB permission fix
- [@jooray](https://github.com/jooray): README docs for key extraction
- [@KrishnaX12](https://github.com/KrishnaX12): README and key-extraction docs
- [@freezed23](https://github.com/freezed23): the Samsung separate-app-sound write-up
- [@MattMaaaan](https://github.com/MattMaaaan): diagnosing and patching navigation location while the phone is locked, the reverse-camera video restart, car audio through Shizuku, the Ford SYNC 2.5 audio crackle and the home screen's map card
- [@l0rdg3x](https://github.com/l0rdg3x): head units on Google's receiver library, audio focus, pausing and resuming the music with the car, the home screen's music card, "Map always big", the desktop head unit's test options, the developer log and its privacy filter, and vehicles.json errors that say where without quoting it
- [@akanshu-sapra](https://github.com/akanshu-sapra): the black screen on Android 8
- [@filipeniquini](https://github.com/filipeniquini): navigation messages for protocol 1.5 head units, calls through the car on the VW Play, and the OBD2 adapter support with the Cockpit car app
- [@jhahvhi](https://github.com/jhahvhi): the bar that vanished behind a full-screen map, the margin under the map card, the calendar card's week ahead, clock styles and custom cards on the dashboard, wireless fixes for screens that rename their Wi-Fi, the Bluetooth LE knob for touch-only screens (#460)
- [@PCCV](https://github.com/PCCV): one frame per USB transfer, for head units that reset the link otherwise
- [@Charlie284](https://github.com/Charlie284): the Xposed module that actually loads
- [@nightlys](https://github.com/nightlys): touchscreen calibration, per head unit (#172)
- [@Pirrotto](https://github.com/Pirrotto): reply by voice from the car screen (#353)
- [@FedericoGritti](https://github.com/FedericoGritti): H.264 parameter sets sent as codec config, a fix for black screens (#553)
- [@poodle64](https://github.com/poodle64): phone apps on the car screen on Android 17 (#464)
- [@jdarowski](https://github.com/jdarowski): Mazda Connect: the video starts only once the car hands over its screen (#457)
- [@Mister-Link](https://github.com/Mister-Link): a software H.264 encoder option (#439)

### Head-unit reports

Thank you for trying AARE in your car. The cars are listed on the wiki: [Tested head units](https://github.com/prototux/AARE/wiki/Tested-head-units).

[@5A52](https://github.com/5A52), [@6600024d](https://github.com/6600024d), [@a-tse](https://github.com/a-tse), [@AlexDalas](https://github.com/AlexDalas), [@alkralor](https://github.com/alkralor), [@balkie31](https://github.com/balkie31), [@breversa](https://github.com/breversa), [@c1fr1](https://github.com/c1fr1), [@cadecomposer](https://github.com/cadecomposer), [@Captainyamez](https://github.com/Captainyamez), [@carelinus](https://github.com/carelinus), [@cfercl](https://github.com/cfercl), [@cinaeco](https://github.com/cinaeco), [@dani203](https://github.com/dani203), [@djshag01](https://github.com/djshag01), [@F4FXL](https://github.com/F4FXL), [@fazlee712](https://github.com/fazlee712), [@filipeniquini](https://github.com/filipeniquini), [@gguzzina](https://github.com/gguzzina), [@Gh61](https://github.com/Gh61), [@gitzone83](https://github.com/gitzone83), [@gogoSpace](https://github.com/gogoSpace), [@Guarmanda](https://github.com/Guarmanda), [@jackburton79](https://github.com/jackburton79), [@JackWeebguy](https://github.com/JackWeebguy), [@Jojo09092007](https://github.com/Jojo09092007), [@kusznier](https://github.com/kusznier), [@l0rdg3x](https://github.com/l0rdg3x), [@Lenrock67](https://github.com/Lenrock67), [@linuxdoggo](https://github.com/linuxdoggo), [@manugerahgunawan](https://github.com/manugerahgunawan), [@masterjuggler](https://github.com/masterjuggler), [@matthias-hoste](https://github.com/matthias-hoste), [@MattMaaaan](https://github.com/MattMaaaan), [@Mcheimech](https://github.com/Mcheimech), [@merdely](https://github.com/merdely), [@mirchisait](https://github.com/mirchisait), [@Murilesco](https://github.com/Murilesco), [@NitpickyPrick](https://github.com/NitpickyPrick), [@NorwegianGoat](https://github.com/NorwegianGoat), [@notsobadd](https://github.com/notsobadd), [@opalek84](https://github.com/opalek84), [@paulhiggs](https://github.com/paulhiggs), [@PCCV](https://github.com/PCCV), [@pgwipeout](https://github.com/pgwipeout), [@Pouch11](https://github.com/Pouch11), [@PuffinDro](https://github.com/PuffinDro), [@ranjowd](https://github.com/ranjowd), [@Reikaze](https://github.com/Reikaze), [@remyzerems](https://github.com/remyzerems), [@rgvxsthi](https://github.com/rgvxsthi), [@Rikardogonc](https://github.com/Rikardogonc), [@RogerAlbrecht](https://github.com/RogerAlbrecht), [@rogerngks](https://github.com/rogerngks), [@rtdtwo](https://github.com/rtdtwo), [@RuneFFF](https://github.com/RuneFFF), [@rutgerputter](https://github.com/rutgerputter), [@Shane11r](https://github.com/Shane11r), [@sheshuv](https://github.com/sheshuv), [@spasticmonkey55-glitch](https://github.com/spasticmonkey55-glitch), [@spawnedc](https://github.com/spawnedc), [@Stuart2423](https://github.com/Stuart2423), [@taage](https://github.com/taage), [@ThomasHawaii](https://github.com/ThomasHawaii), [@toas-koas](https://github.com/toas-koas), [@tylertneal](https://github.com/tylertneal), [@uberhalit](https://github.com/uberhalit), [@WamuuWasAwaken](https://github.com/WamuuWasAwaken), [@wisemonkey](https://github.com/wisemonkey), [@xaoc7](https://github.com/xaoc7)

### Reports and ideas

- [@sadorowo](https://github.com/sadorowo): a car that stops acknowledging audio (#82)
- [@henkv1](https://github.com/henkv1): connections from the phone itself (#131)
- [@kveld9](https://github.com/kveld9): the translations (#51)
- [@Ronsone](https://github.com/Ronsone): the Audi A3's authentication answer (#43)
- [@pollio2008](https://github.com/pollio2008): more navigation apps on the phone screen (discussion #150)
- [@Delgrey](https://github.com/Delgrey): Open Headunit (discussion #47)
- [@Pirrotto](https://github.com/Pirrotto): navigation with the phone locked (#329)
- [@burtshulman](https://github.com/burtshulman): Android 6 and 7 (discussion #314)
- [@Josvanhout](https://github.com/Josvanhout): TomTom GO and OsmAnd not resizing to full width after leaving the dashboard (#413)
- [@5kat3R](https://github.com/5kat3R): TomTom GO and OsmAnd not resizing to full width after leaving the dashboard (#413)
- [@wisemonkey](https://github.com/wisemonkey): a plaintext service discovery response dropped after TLS (#418)
- [@masterjuggler](https://github.com/masterjuggler): the steering-wheel voice button's long press with no key-up (#423)
- [@kevdpow](https://github.com/kevdpow): found the black screen on a Toyota head unit whose encoder sends no codec config (#572, fix #573)
- [@Lareddz](https://github.com/Lareddz): confirmed the codec config fix on an Audi Q3 with a Snapdragon phone (#573)

### Tips

- [@teccheck](https://github.com/teccheck): the `adb root` audio grant.

## License

GPL-3.0-or-later (see [LICENSE](LICENSE)). The protobuf definitions come from aasdk
(GPL-3.0-or-later, see [aap/src/main/proto/NOTICE.md](aap/src/main/proto/NOTICE.md)).
The Retro theme's clock uses the DSEG7 Classic font by keshikan (SIL Open Font License 1.1, see
[app/src/main/assets/licenses/DSEG-LICENSE.txt](app/src/main/assets/licenses/DSEG-LICENSE.txt)).
The Color flow theme's buttons are lettered in Roboto Mono by the Roboto Mono Project Authors (SIL Open Font License 1.1, see
[app/src/main/assets/licenses/ROBOTO-MONO-LICENSE.txt](app/src/main/assets/licenses/ROBOTO-MONO-LICENSE.txt)),
and their thin icons are Google's Material Symbols (Apache License 2.0).

Not affiliated with or endorsed by Google or Apple. Android Auto is a trademark of Google LLC;
CarPlay is a trademark of Apple Inc.
