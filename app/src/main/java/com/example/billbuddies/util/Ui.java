package com.example.billbuddies.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.billbuddies.R;
import com.example.billbuddies.databinding.ItemRowBinding;

public final class Ui {
    private Ui() {
    }

    public static String text(EditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }

    public static void toast(Context context, int messageId) {
        Toast.makeText(context, messageId, Toast.LENGTH_LONG).show();
    }

    public static void error(Context context, String error) {
        Toast.makeText(context, context.getString(R.string.err_generic, error), Toast.LENGTH_LONG).show();
    }

    // hängt eine Zeile an eine Liste an
    public static ItemRowBinding addRow(LinearLayout container, String title, String subtitle, String amount) {
        ItemRowBinding row = ItemRowBinding.inflate(LayoutInflater.from(container.getContext()), container, true);
        row.tvTitle.setText(title);
        row.tvSubtitle.setText(subtitle);
        row.tvSubtitle.setVisibility(subtitle == null ? View.GONE : View.VISIBLE);
        row.tvAmount.setText(amount);
        return row;
    }

    // öffnet einen Screen ohne Zurück
    public static void restart(Activity from, Class<?> target) {
        Intent intent = new Intent(from, target);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        from.startActivity(intent);
    }

    public static void openForGroup(Context context, Class<?> target, String groupId) {
        Intent intent = new Intent(context, target);
        intent.putExtra(Constants.EXTRA_GROUP_ID, groupId);
        context.startActivity(intent);
    }
}
