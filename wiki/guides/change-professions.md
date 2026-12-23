# Change the Professions

[← Back to README](../../README.md)

The add-on writes its files to `plugins/MCIdentityProfessionExamples/professions/` when that
folder does not exist. After that the files are yours: an update never overwrites them.
Restart the server after a change.

| You want to | Do this |
|---|---|
| Change a profession | Edit its file. |
| Remove a profession | Delete its file. It does not come back. |
| Get all examples back | Delete the whole `professions` folder. |
| Add your own profession | Put its file in `plugins/MCIdentity/professions/`. |
| Replace an example | Put a file with the same `system_code` in `plugins/MCIdentity/professions/`. Files there win. |

Keep the `system_code` of a profession that players already wear. Their level and EXP are
stored under it.

## Coming from MCIdentity 6.0.0 or older

Older versions of MCIdentity wrote these 21 files into `plugins/MCIdentity/professions/`. They
stay there and keep working, so you do not need this add-on. If you want the add-on to
provide them, delete the old files that you did not change.
