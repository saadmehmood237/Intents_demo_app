package com.android.intentsapp;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.android.intentsapp.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class IntentDetailActivity extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 100;

    private String intentType = "CALL";

    private LinearLayout inputContainer;
    private TextInputLayout tilPrimary;
    private TextInputLayout tilSecondary;
    private TextInputLayout tilTertiary;
    private TextInputEditText etPrimary;
    private TextInputEditText etSecondary;
    private TextInputEditText etTertiary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent_detail);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.background));


        String title = getIntent().getStringExtra("title");
        intentType = getIntent().getStringExtra("type");
        if (intentType == null) {
            intentType = "CALL";
        }
        if (title == null) {
            title = "";
        }

        ImageView iconView = findViewById(R.id.iv_icon);
        TextView titleView = findViewById(R.id.tv_title);
        TextView descriptionView = findViewById(R.id.tv_description);
        MaterialButton actionButton = findViewById(R.id.btn_action);

        inputContainer = findViewById(R.id.input_container);
        tilPrimary = findViewById(R.id.til_primary);
        tilSecondary = findViewById(R.id.til_secondary);
        tilTertiary = findViewById(R.id.til_tertiary);
        etPrimary = findViewById(R.id.et_primary);
        etSecondary = findViewById(R.id.et_secondary);
        etTertiary = findViewById(R.id.et_tertiary);

        titleView.setText(title);
        setupInputFields(intentType);

        switch (intentType) {
            case "SMS":
                iconView.setImageResource(R.drawable.ic_sms);
                descriptionView.setText(R.string.desc_sms);
                actionButton.setText(R.string.btn_send_sms);
                actionButton.setOnClickListener(v -> openSms());
                break;
            case "EMAIL":
                iconView.setImageResource(R.drawable.ic_email);
                descriptionView.setText(R.string.desc_email);
                actionButton.setText(R.string.btn_send_email);
                actionButton.setOnClickListener(v -> openEmail());
                break;
            case "CAMERA":
                iconView.setImageResource(R.drawable.ic_camera);
                descriptionView.setText(R.string.desc_camera);
                actionButton.setText(R.string.btn_open_camera);
                actionButton.setOnClickListener(v -> requestCameraAndOpen());
                break;
            case "GALLERY":
                iconView.setImageResource(R.drawable.ic_gallery);
                descriptionView.setText(R.string.desc_gallery);
                actionButton.setText(R.string.btn_pick_image);
                actionButton.setOnClickListener(v -> openGallery());
                break;
            case "SHARE":
                iconView.setImageResource(R.drawable.ic_share);
                descriptionView.setText(R.string.desc_share);
                actionButton.setText(R.string.btn_share_text);
                actionButton.setOnClickListener(v -> openShare());
                break;
            case "WEBSITE":
                iconView.setImageResource(R.drawable.ic_website);
                descriptionView.setText(R.string.desc_website);
                actionButton.setText(R.string.btn_open_website);
                actionButton.setOnClickListener(v -> openWebsite());
                break;
            case "MAP":
                iconView.setImageResource(R.drawable.ic_map);
                descriptionView.setText(R.string.desc_map);
                actionButton.setText(R.string.btn_open_map);
                actionButton.setOnClickListener(v -> openMap());
                break;
            case "CALL":
            default:
                iconView.setImageResource(R.drawable.ic_call);
                descriptionView.setText(R.string.desc_call);
                actionButton.setText(R.string.btn_dial);
                actionButton.setOnClickListener(v -> openDial());
                break;
        }
    }

    private void setupInputFields(String type) {
        tilPrimary.setVisibility(View.GONE);
        tilSecondary.setVisibility(View.GONE);
        tilTertiary.setVisibility(View.GONE);
        inputContainer.setVisibility(View.VISIBLE);

        etPrimary.setText("");
        etSecondary.setText("");
        etTertiary.setText("");

        switch (type) {
            case "CALL":
                showPrimary(R.string.hint_phone, InputType.TYPE_CLASS_PHONE);
                break;
            case "SMS":
                showPrimary(R.string.hint_phone, InputType.TYPE_CLASS_PHONE);
                showSecondary(R.string.hint_message, InputType.TYPE_CLASS_TEXT);
                break;
            case "EMAIL":
                showPrimary(R.string.hint_email, InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
                showSecondary(R.string.hint_subject, InputType.TYPE_CLASS_TEXT);
                showTertiary(R.string.hint_email_body);
                break;
            case "WEBSITE":
                showPrimary(R.string.hint_website, InputType.TYPE_TEXT_VARIATION_URI);
                break;
            case "MAP":
                showPrimary(R.string.hint_location, InputType.TYPE_CLASS_TEXT);
                break;
            case "SHARE":
                showPrimary(R.string.hint_share_text, InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
                break;
            case "CAMERA":
            case "GALLERY":
                inputContainer.setVisibility(View.GONE);
                break;
            default:
                break;
        }
    }

    private void showPrimary(int hintRes, int inputType) {
        tilPrimary.setVisibility(View.VISIBLE);
        tilPrimary.setHint(hintRes);
        etPrimary.setInputType(inputType);
    }

    private void showSecondary(int hintRes, int inputType) {
        tilSecondary.setVisibility(View.VISIBLE);
        tilSecondary.setHint(hintRes);
        etSecondary.setInputType(inputType);
    }

    private void showTertiary(int hintRes) {
        tilTertiary.setVisibility(View.VISIBLE);
        tilTertiary.setHint(hintRes);
    }

    private String getPrimaryText() {
        if (etPrimary.getText() == null) {
            return "";
        }
        return etPrimary.getText().toString().trim();
    }

    private String getSecondaryText() {
        if (etSecondary.getText() == null) {
            return "";
        }
        return etSecondary.getText().toString().trim();
    }

    private String getTertiaryText() {
        if (etTertiary.getText() == null) {
            return "";
        }
        return etTertiary.getText().toString().trim();
    }

    private boolean requireField(String value, int errorRes) {
        if (!TextUtils.isEmpty(value)) {
            return true;
        }
        Toast.makeText(this, errorRes, Toast.LENGTH_SHORT).show();
        return false;
    }

    private void openDial() {
        String phone = getPrimaryText();
        if (!requireField(phone, R.string.error_phone_required)) {
            return;
        }

        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phone));
        startActivitySafe(intent);
    }

    private void openSms() {
        String phone = getPrimaryText();
        String message = getSecondaryText();
        if (!requireField(phone, R.string.error_phone_required)) {
            return;
        }
        if (!requireField(message, R.string.error_message_required)) {
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:" + phone));
        intent.putExtra("sms_body", message);
        startActivitySafe(intent);
    }

    private void openEmail() {
        String email = getPrimaryText();
        String subject = getSecondaryText();
        String body = getTertiaryText();
        if (!requireField(email, R.string.error_email_required)) {
            return;
        }
        if (!requireField(subject, R.string.error_subject_required)) {
            return;
        }
        if (!requireField(body, R.string.error_body_required)) {
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body);
        startActivitySafe(intent);
    }

    private void requestCameraAndOpen() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
            return;
        }

        ActivityCompat.requestPermissions(
                this,
                new String[]{Manifest.permission.CAMERA},
                REQUEST_CAMERA_PERMISSION
        );
    }

    private void openCamera() {
        Intent intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        startActivitySafe(intent);
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK,
                android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivitySafe(intent);
    }

    private void openShare() {
        String text = getPrimaryText();
        if (!requireField(text, R.string.error_share_text_required)) {
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        startActivitySafe(Intent.createChooser(intent, getString(R.string.share_chooser_title)));
    }

    private void openWebsite() {
        String url = getPrimaryText();
        if (!requireField(url, R.string.error_url_required)) {
            return;
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivitySafe(intent);
    }

    private void openMap() {
        String location = getPrimaryText();
        if (!requireField(location, R.string.error_location_required)) {
            return;
        }

        Uri mapUri;
        if (location.contains(",")) {
            mapUri = Uri.parse("geo:" + location + "?q=" + location);
        } else {
            mapUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        }

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(mapUri);
        startActivitySafe(intent);
    }

    private void startActivitySafe(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.no_app_found, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode != REQUEST_CAMERA_PERMISSION) {
            return;
        }

        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            Toast.makeText(this, R.string.camera_permission_denied, Toast.LENGTH_SHORT).show();
        }
    }
}
