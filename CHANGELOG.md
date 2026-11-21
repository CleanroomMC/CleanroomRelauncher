# Changelog

## [1.4.0] - 2026-11-22

### Added
- Apply any `+jvmArgs` declared by Cleanroom's version manifests to the relaunched JVM
- Honour `compatibleJavaMajors` from version manifests, finding or provisioning a compatible Java when the configured one does not match
- Pass `-XstartOnFirstThread` on macOS so SDL can start its Cocoa video driver

### Changed
- Fetch up to 100 entries from GitHub releases

### Fixed
- A pinned Cleanroom version missing from the fetched release list is now resolved instead of being dropped
- Fall back to the stale cached release list when fetching releases from both Maven and GitHub fails
- A disabled relauncher no longer queries Maven and GitHub for releases, or fails when they are unreachable
- Only download and classpath libraries whose rules allow the current OS and architecture

## [1.3.0] - 2026-10-22

### Changed
- Fetch Cleanroom releases from CleanroomMC's Maven first, with GitHub as the fallback
- Java arguments now support multiple whitespace, quotes and escape characters
- Removed eMudhra's emSign root CAs from the bundled CA certs used on Java 8u101 and older, following their distrust after the eMudhra key compromise

### Fixed
- Crash with `No Cleanroom releases are available to relaunch with.` when GitHub returns an empty release list
- An empty cached release list no longer persists, it is fetched again on the next launch
- `accessToken` is no longer printed in the relauncher's debug log
- Loading popups no longer flash briefly on later launches when nothing needs downloading

## [1.2.1] - 2026-10-15

### Changed
- Use the same User-Agent across the board for downloads, fixes issue with recent updates to Cloudflare's Browser Integrity Checks

## [1.2.0] - 2026-10-13

### Added
- Support for Cleanroom 0.7.x releases and its new MultiMC pack layout

### Fixed
- Crash with `NoSuchFileException: /patches/net.minecraft.json` when relaunching into a 0.7.x release

## [1.1.6] - 2026-10-11

### Fixed
- Files being re-downloaded on every launch when they do not come with a comparable hash or algorithm

## [1.1.5] - 2026-10-10

### Changed
- Downloads now time out per file (10 seconds to connect, 30 seconds to read) and retry up to 3 times, replacing the overall 3 minutes cap

### Fixed
- Interrupted or truncated Java downloads leaving behind a broken install that gets picked up on later launches
- Java provisioning downloading builds for the wrong architecture, operating system or C library (musl/glibc)
- Provisioned Java installs nested inside Cleanroom's home directory not being detected

## [1.1.4] - 2026-09-07

### Changed
- Capped 3 minutes timeout on fetching versions and downloading

## [1.1.3] - 2026-08-28

### Fixed
- Issue with transitive dependencies causing crash

## [1.1.2] - 2026-08-23

### Fixed
- Logic concerning whether to notify the user of the latest Cleanroom release

## [1.1.1] - 2026-08-20

### Added
- Ability to change Cleanroom's home directory (where Relauncher & Java provisioning caches data) via `cleanroom.homeDir` property

## [1.1.0] - 2026-08-18

### Added
- CleanroomMC maven fallback for releases

## [1.0.5] - 2026-08-14

### Fixed
- Extraction of installations in older macOS's failing 

## [1.0.4] - 2026-08-13

### Fixed
- Java option arguments being picked up during installations being parsed

## [1.0.3] - 2026-08-09

### Fixed
- Scaling issues on X11 compositing environments

## [1.0.2] - 2026-08-04

### Fixed
- GUI not working properly on certain Linux compositors

### Changed
- Better sensitivity on certain scrollbars
- Disabled resizing

## [1.0.1] - 2026-07-27

### Added
- More robust way of checking for fonts to use

### Fixed
- Some instances where text isn't being rendered on the UI

## [1.0.0] - 2026-07-25

### Added
- Dark Theme

### Changed
- Menu, to be "modern" with inclusion of rounded corners, pill buttons
- More readable and softer font selection
- Better scaling
- Removed duplicate UI code

### Fixed
- Arguments list not responding properly if checkboxes are ticked/unticked
- Errors not handled properly pertaining reading of configuration
- Taskbar window previews not working

## [0.6.3] - 2026-07-14

### Fixed
- Errors when parsing installations

## [0.6.2] - 2026-07-05

### Fixed
- Duplicate downloads as the downloader is now cleaned up to avoid this from happening

## [0.6.1] - 2026-07-02

### Changed
- Stopped shading in `com.google.code.gson` in relauncher
- Shade in `org.apache.commons.compress` version `1.28.0` to avoid issues

## [0.6.0] - 2026-06-30

### Added
- Download hash validation for Cleanroom packs and libraries
- Configuration options to clear the relauncher cache folder and provisioned Java folder
- Option to disable querying GitHub for release updates

### Fixed
- Incompatibility with new file names
- Update notification behavior to avoid redundant prompts
- Redundant release/config save calls during relaunch setup
- Temurin vendor matching/internal naming

### Changed
- Reworked Java provisioning to use JavaUtils's provisioning APIs
- Improved cache deletion by walking files safely before removal
- Added network timeouts and request headers when querying GitHub releases

## [0.5.0] - 2026-05-11

### Added
- Notification Screen
- Update Screen

### Changed
- Conform to CF standards

## [0.4.0] - 2026-03-20

### Added
- Auto-provisioning of Java installations
- In-game configuration menu (accessed through the mod menu)

### Changed
- Settings GUI to look a little better
- First-time users normally interacts with the GUI before relaunching, though now it may be skipped if Automatic Install options are filled, for modpack distribution purposes

## [0.3.2] - 2025-12-11

### Fixed
- Issues with file paths on some systems and locales
- Stop scanning the entirety of `/opt` on Linux (updated JavaUtils to 1.1.5)

## [0.3.1] - 2025-10-08

### Added
- Respect the launcher's original heap space setting arguments (-Xms, -Xmx) if none is specified in the configuration

### Fixed
- Compatibility with newer MMC pack formats (starting from Cleanroom 0.3.19)
- Encode and decode configuration with UTF-8
- Some Linux installs not being detected properly (updated JavaUtils to 1.1.3)

### Changed
- Thanks to @ZZZank, using MethodHandles to call the wrapper class's main method instead of standard reflection, allows for a cleaner stacktrace

## [0.3.0] - 2025-07-08

### Added
- 1hr time-to-live for cached releases, this should be temporary and a better solution may come

### Fixed
- Arguments being piped into relaunched process
- Improved performance with wrapper, as it triggered Windows Defender and hiked CPU percentage

### Changed
- Added exclamation mark at the beginning of file for Forge to load relauncher's coremod earlier
- Simplified checking and replacing of wrapper classes if it ever updates

## [0.2.6] - 2025-05-10

### Fixed
- Arguments not being passed to the relaunching process properly (thanks to @PrototypeTrousers for the fix)

## [0.2.5] - 2025-04-24

### Fixed
- Arguments being left out of the relaunching process

## [0.2.4] - 2025-04-10

### Fixed
- Fix some Java installs not being detected properly on non-Windows systems

### Changed
- Updated JavaUtils

## [0.2.3] - 2025-04-09

### Fixed
- Edge-case when creating file when parent directory may not exist

## [0.2.2] - 2025-04-08

### Fixed
- Some java paths not being properly recognized and parsed

### Changed
- Updated JavaUtils

## [0.2.1] - 2025-04-06

### Added
- More useful debug, logs and dialog messages

### Fixed
- Window not closed properly after the first relaunch

### Changed
- Disallowed Java installs below Java 21 from being detected
- Disallowed Java installs below Java 21 from working

## [0.2.0] - 2025-04-04

### Added
- Auto Java Detection
- Java 9+ Process API usage to check if parent process is alive, much more reliable than older method
- Certs fix for older Java 8 users
- Relauncher now pops up if a newer Cleanroom version is fetched

### Changed
- Configuration now moved to `config/relauncher.json`

### Fixed
- Various GUI scaling, position issues

## [0.1.2] - 2025-03-13

### Fixed
- Malformed jar + wrapper locations being used

## [0.1.1] - 2025-03-12

### Added
- Wrapper class as entrypoint to ensure the relaunched process exits properly when the original process is killed
- Dropdown selector for Cleanroom versions
- Java path selector with a file chooser dialog
- Logo as icon
- Focusing on text field and un-focusing working
- Log when relauncher is exited without specifying a release
- Overhauled component sizing/scaling thanks to @tttsaurus

### Changed
- Relauncher window now has a system conforming look and feel

### Fixed
- The relauncher now appears on the taskbar

## [0.1.0] - 2025-03-07

### Added
- Relaunches Cleanroom's major versions