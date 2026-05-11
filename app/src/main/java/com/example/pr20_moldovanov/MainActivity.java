package com.example.pr20_moldovanov;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    private EditText editMessage;
    private Button btnSend;
    private TextView tvData;

    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editMessage = findViewById(R.id.editMessage);
        btnSend = findViewById(R.id.btnSend);
        tvData = findViewById(R.id.tvData);


        mDatabase = FirebaseDatabase.getInstance().getReference();


        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = editMessage.getText().toString().trim();
                if (!msg.isEmpty()) {

                    mDatabase.child("message").setValue(msg);
                    editMessage.setText("");
                }
            }
        });


        mDatabase.child("message").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                String value = snapshot.getValue(String.class);
                if (value != null) {
                    tvData.setText("Последнее сообщение: " + value);
                } else {
                    tvData.setText("Нет данных");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                tvData.setText("Ошибка: " + error.getMessage());
            }
        });
    }
}