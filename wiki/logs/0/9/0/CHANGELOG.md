# Changelog: 0.9.0

**Released:** 2027-01-01

The professions now go to MCIdentityProfessions, which left the MCIdentity core.

## Changed

- Needs MCIdentity 9.0.0 or newer and MCIdentityProfessions 0.1.0 or newer.

## Upgrading

Stop the server, update MCIdentity, add MCIdentityProfessions, replace this jar and start the server. Changes you made to an example profession stay. Your own professions that were saved in the settings of MCIdentity must be saved again under `MCIdentityProfessions`.
