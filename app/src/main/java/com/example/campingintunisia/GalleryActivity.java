package com.example.campingintunisia;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GalleryActivity extends AppCompatActivity {
    private ImageView img1, img2, img3, img4, img5, img6, img7, img8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gallery);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        img1 = findViewById(R.id.imageView1);
        img2 = findViewById(R.id.imageView2);
        img3 = findViewById(R.id.imageView3);
        img4 = findViewById(R.id.imageView4);
        img5 = findViewById(R.id.imageView5);
        img6 = findViewById(R.id.imageView6);
        img7 = findViewById(R.id.imageView7);
        img8 = findViewById(R.id.imageView8);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis);

                builder.setTitle("camping Image")
                        .setMessage("Great nature views")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis1);

                builder.setTitle("camping Image")
                        .setMessage("Good peaceful atmosphere")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis2);

                builder.setTitle("camping Image")
                        .setMessage("Fresh open air")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis2);

                builder.setTitle("camping Image")
                        .setMessage("Pure wilderness vibes")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis4);

                builder.setTitle("camping Image")
                        .setMessage("Perfect camping spot.")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis5);

                builder.setTitle("camping Image")
                        .setMessage("Stunning scenic landscape")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis6);

                builder.setTitle("camping Image")
                        .setMessage("Amazing outdoor adventure.")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis7);

                builder.setTitle("camping Image")
                        .setMessage("Quiet hidden gem.")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View dialogView = getLayoutInflater().inflate(R.layout.alert_dialog,null);
                ImageView dialogImageView = dialogView.findViewById(R.id.dialogImage);
                dialogImageView.setImageResource(R.drawable.tunis1);

                builder.setTitle("camping Image")
                        .setMessage("Good peaceful atmosphere")
                        .setCancelable(true)
                        .setView(dialogView)
                        .setPositiveButton("close",new DialogInterface.OnClickListener(){

                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        }).show();
            }
        });
    }

    public void showHomepage(View view) {
        Intent i1 = new Intent(this,MainActivity.class);
        startActivity(i1);
    }

    public void exitToHomePage(View view) {
        finish();
    }
}