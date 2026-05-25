package com.example.booklibrary;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.booklibrary.adapters.CardAdapter;

import java.util.ArrayList;

public class TestActivity extends AppCompatActivity {
    Button backButton;
    ArrayList<String> book_title;
    CardAdapter cardAdapter;
    RecyclerView recyclerView;
    MyDatabaseHelper myDB;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test);
        backButton = findViewById(R.id.back_button);
        myDB = new MyDatabaseHelper(TestActivity.this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView = findViewById(R.id.recyclerView);
        book_title = new ArrayList<>();

        storeDataInArrays();

        cardAdapter = new CardAdapter(TestActivity.this, book_title);
        recyclerView.setAdapter(cardAdapter);
        //recyclerView.setLayoutManager(new LinearLayoutManager(TestActivity.this));
        recyclerView.setLayoutManager(new GridLayoutManager(TestActivity.this,2));

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TestActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });
    }

    void storeDataInArrays(){
        Cursor cursor = myDB.readAllData();
        if(cursor.getCount() == 0 ){
            Toast.makeText(this,"No data",Toast.LENGTH_SHORT);
        } else{
            while(cursor.moveToNext()){
                book_title.add(cursor.getString(1));

            }
        }
    }
}
