# ClientApp for ContentProvider Tutorial

This application is designed to demonstrate how to consume data from a `ContentProvider` in another application. It queries the `DataProvider` app to retrieve user information.

## Features
- **Android 11+ Compatibility**: Includes `<queries>` in the manifest to interact with the provider.
- **Data Retrieval**: Uses `ContentResolver` to query `content://zeev.fraiman.dataprovider.provider/users`.
- **UI Output**: Displays results in a scrollable `TextView`.
- **Error Handling**: Detects if the provider is unavailable or if no data is returned.

## Technical Details
- **Authority**: `zeev.fraiman.dataprovider.provider`
- **Columns**: `_id`, `name`, `last_name`, `year`
- **Target Package**: `zeev.fraiman.dataprovider`
