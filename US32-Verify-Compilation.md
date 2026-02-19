# US32 Verify Compilation

US32, "Verify compilation after changes," completed.

## Steps Completed:
- Switched between JDK 21 and 22
- Ran "gradle clean build"
- Reviewed Gradle "Problems Report" html file
- 97 warnings identified (mostly deprecated feature usage)
- Project successfully builds in JDK 21 and 22

## Notes:
- Warning currently exist in files that have not been modified by this Sprint
- No code changes were made