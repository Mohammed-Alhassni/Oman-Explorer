package com.example.omanexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {
    Button btnlogin;
    EditText username, password;
    DBHelper myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        btnlogin=findViewById(R.id.btnLogin);
        username=findViewById(R.id.edittextusernamelogin);
        password=findViewById(R.id.edittextpasswordlogin);
        myDB=new DBHelper(this);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String user=username.getText().toString();
                String pass=password.getText().toString();
                if (user.equals("")||pass.equals(""))
                {
                    Toast.makeText(Login.this, "Please enter the credentials", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Boolean result= myDB.checkUsernamePassword(user,pass);
                    if(result==true)
                    {
                        Intent intent=new Intent(getApplicationContext(), Home.class);
                        startActivity(intent);
                    }
                    else
                    {
                        Toast.makeText(Login.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}