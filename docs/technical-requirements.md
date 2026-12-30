# Kiddos v1: Technical Requirements

Status: **Final, approved 2026-12-29**. Implements the [functional requirements](functional-requirements.md) (cited as FR). Terms in capitals are defined in [GLOSSARY.md](../GLOSSARY.md).

## 1. Platform

- 1.1 **Server**: a 64-bit PC or laptop with at least 4 GB of memory, running Windows, macOS or Linux with Docker. It must stay on and awake. Raspberry Pi is not supported in v1.
- 1.2 **Clients**: current versions of Safari on iPhone, Chrome on Android and ChromeOS, and the main browsers on Windows, macOS and Ubuntu.
- 1.3 The app is used through a home-screen or desktop shortcut to the server's IP address.
- 1.4 Everyday use needs no internet connection. Installing and upgrading do.

## 2. Architecture

- 2.1 **Backend**: one Spring Boot 4 application on Java 25.
- 2.2 **Frontend**: one React and TypeScript app built with Vite, containing both interfaces. The Java application serves the built files.
- 2.3 **Database**: SQLite, with versioned schema changes applied automatically at startup.
- 2.4 **Photos**: files on disk, referenced from the database. They are shrunk on the device before upload (about 300 KB), which also strips location data.
- 2.5 **Packaging**: Docker Compose. Data lives outside the container, so replacing the container never loses it.

## 3. Network and certificate

- 3.1 All traffic uses HTTPS with a certificate the installation creates itself. See [ADR 0001](adr/0001-self-made-certificate.md).
- 3.2 The Admin reserves a fixed IP address in the router and enters it at setup.
- 3.3 The server renews its own certificate automatically, without devices needing to be set up again.
- 3.4 Step-by-step certificate and shortcut instructions are provided for iPhone, Android, ChromeOS, Windows, macOS and Ubuntu.
- 3.5 Nothing is exposed to the internet, and no router ports are opened.

## 4. Offline Check-ins

- 4.1 The app opens without the server and can record Check-ins, including photos, on the device.
- 4.2 Waiting Check-ins are sent when the app is next opened, or already open, on the home network. The app shows how many are waiting.
- 4.3 Each Check-in gets a unique ID on the device, so sending it twice never counts it twice.
- 4.4 The recorded time is kept and decides the day the Check-in counts for (FR 5.7).
- 4.5 On a shared device, waiting Check-ins stay tied to the Member who recorded them. An expired sign-in does not discard them.
- 4.6 Known limit: waiting Check-ins exist only on that device and are lost if its browser data is cleared.

## 5. Sign-in and security

- 5.1 At first start, the installer prints a one-time setup code, needed to create the Admin.
- 5.2 Sign-ins last 30 days per device. Members can switch on a shared device.
- 5.3 Children's PINs have at least 4 digits and lock for a few minutes after 5 wrong tries. Parents' and the Admin's passwords have the same lock.
- 5.4 Passwords and PINs are stored only as salted hashes.
- 5.5 Parents reset Children's PINs. The Admin resets Parents' passwords. The Admin's own password is reset by a command on the server.
- 5.6 The server enforces Family separation and visibility (FR 2.2, FR 8) on every request, including for photos. Hiding something in the interface is not enough.
- 5.7 Stored data is protected by the computer's own disk encryption, not by the app.

## 6. Extendability

- 6.1 **Goal Types** are self-contained modules that define their settings, progress calculation and display. Adding one needs a new release.
- 6.2 **Roles** are named lists of permissions. Code checks permissions, never Role names. v1 has no screen for editing Roles.
- 6.3 Admin is separate from Family Roles.

## 7. Time and language

- 7.1 Each Family has one time zone and a chosen first day of the week. Days end at midnight.
- 7.2 v1 is in English only, with all wording kept in one place for later translation.

## 8. Backup, Purge and upgrades

- 8.1 Nightly backups are optional and off by default. The Admin chooses the folder, ideally on another drive, and the last 14 copies are kept.
- 8.2 A backup covers the database, photos and certificate files. A restore command is included.
- 8.3 A backup is always taken before a Purge or an upgrade.
- 8.4 Purged items remain in older backups until those are deleted or expire.
- 8.5 The Admin upgrades with one command. There are no automatic upgrades.

## 9. Quality

- 9.1 All code follows the [coding standards](coding-standards.md), enforced by the build. The full build runs on every push through GitHub Actions.
- 9.2 Before each release, the app is checked by hand on a real iPhone and Android phone.
- 9.3 Windows, macOS and Linux servers are all supported, each with its own setup instructions. Ubuntu comes first, as the owner's server runs it. Installation on Windows and macOS is checked by hand before the first public release (10.2).

## 10. Distribution

- 10.1 Until it has worked in the owner's home, the image is built on the server.
- 10.2 After that, GitHub builds and publishes public images. The project is licensed under Apache License 2.0.

## 11. Build order

0. **Toolchain**: an empty app that passes every check in the coding standards on Java 25, with `main` protected
1. **Prove the risky part**: certificate, shortcut and one offline Check-in with a photo, on real devices. Also confirm that the certificate authority can be limited to the server's address.
2. **Families, sign-in and Roles**
3. **Goals, Check-ins, Evidence and Review**
4. **Bounties and reminders**
5. **Dashboard**
6. **Removal, backups and upgrades**

Each step is usable on its own. If step 1 fails on any device type, revisit ADR 0001 before continuing.
