package zeev.fraiman.clientapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.database.Cursor;
import android.net.Uri;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvOutput = findViewById(R.id.tvOutput);
        Button btnRead = findViewById(R.id.btnRead);

        btnRead.setOnClickListener(v -> readData());
    }

    private void readData() {
        Uri uri = Uri.parse("content://zeev.fraiman.dataprovider.provider/users");
        Cursor cursor = getContentResolver().query(uri, null, null, null, null);

        if (cursor == null) {
            tvOutput.setText(R.string.provider_not_available);
            return;
        }

        if (cursor.getCount() == 0) {
            tvOutput.setText(R.string.no_data);
            cursor.close();
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String lastName = cursor.getString(cursor.getColumnIndexOrThrow("last_name"));
            int year = cursor.getInt(cursor.getColumnIndexOrThrow("year"));

            builder.append("ID: ").append(id)
                    .append(", Name: ").append(name)
                    .append(" ").append(lastName)
                    .append(", Year: ").append(year)
                    .append("\n\n");
        }
        cursor.close();
        tvOutput.setText(builder.toString());
    }
}