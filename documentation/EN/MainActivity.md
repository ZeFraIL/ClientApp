# Class: MainActivity
**Package**: `zeev.fraiman.clientapp`

**Description**: This is the primary activity of the ClientApp. It manages the user interface, including the button to trigger data reading and the display of retrieved records. It orchestrates the communication with the external `DataProvider` via `ContentResolver`.

## Methods

### `onCreate(Bundle savedInstanceState)`
- **Description**: Standard lifecycle method called when the activity is starting.
- **Functionality**:
    - Enables edge-to-edge layout.
    - Sets the content view to `activity_main.xml`.
    - Handles window insets for proper padding.
    - Initializes UI components (`Button`, `TextView`).
    - Attaches a click listener to the "Read" button to invoke `readData()`.

### `readData()`
- **Description**: Performs the actual data retrieval from the external content provider.
- **Functionality**:
    - Defines the provider's URI.
    - Uses `getContentResolver().query()` to fetch data.
    - Checks if the returned `Cursor` is null (indicating the provider is unavailable).
    - Checks if the `Cursor` is empty.
    - Iterates through the `Cursor` to read columns `_id`, `name`, `last_name`, and `year`.
    - Formats the data into a string and displays it in the `tvOutput` TextView.
    - Safely closes the `Cursor` after use.
