package com.example.booklibrary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddActivity extends AppCompatActivity {
    EditText title_input, author_input, pages_input;
    Button addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ///  is there a better way to do this?
        title_input = findViewById(R.id.title_input);
        author_input = findViewById(R.id.author_input);
        pages_input = findViewById(R.id.pages_input);

        String title = title_input.getText().toString().trim();
        String author = author_input.getText().toString().trim();
        String pagesText = pages_input.getText().toString().trim();

        /// end

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);



        addButton = findViewById(R.id.addButton);
       addButton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               // empty inputs
           if(title.isEmpty() || author.isEmpty() || pagesText.isEmpty()){
               Toast.makeText(AddActivity.this, "Please fill in all fields",
                       Toast.LENGTH_SHORT).show();

               return;
           }
            // if pages are not a number
            try{
                int pages = Integer.parseInt(pagesText);
            } catch (NumberFormatException e){
                Toast.makeText(AddActivity.this, "Pages must be a number",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            MyDatabaseHelper myDB = new MyDatabaseHelper(AddActivity.this);
            myDB.addBook(
                    title_input.getText().toString().trim(),
                    author_input.getText().toString().trim(),
                    Integer.valueOf(pages_input.getText().toString().trim()));

               /** sends the user back to the home page when the add action.
                oddly enough this somewhat "fixes" the crash, instead of crashing
                it seems to put you on the home page for null values
                * See {@link com.example.booklibrary.MyDatabaseHelper} for more details.
                */

               Intent intent = new Intent(AddActivity.this,MainActivity.class);
               startActivity(intent);
           }
       });


        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }
}