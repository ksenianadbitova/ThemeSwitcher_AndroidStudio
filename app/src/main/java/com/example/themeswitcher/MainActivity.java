package com.example.themeswitcher;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public class MainActivity extends AppCompatActivity {

    private MaterialButtonToggleGroup toggleGroup;
    private MaterialButton btnLight, btnDark, btnSystem, btnExample;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Применяем сохраненную тему перед созданием activity
        int savedTheme = ThemeManager.loadThemeMode(this);
        ThemeManager.applyTheme(savedTheme);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupThemeToggle();
        setupExampleButton();
    }

    private void initViews() {
        toggleGroup = findViewById(R.id.toggleGroup);
        btnLight = findViewById(R.id.btnLight);
        btnDark = findViewById(R.id.btnDark);
        btnSystem = findViewById(R.id.btnSystem);
        btnExample = findViewById(R.id.btnExample);
    }

    private void setupThemeToggle() {
        // Устанавливаем текущий выбор с учетом системной темы
        int currentTheme = ThemeManager.getCurrentThemeFromPrefs(this);

        if (currentTheme == ThemeManager.MODE_LIGHT) {
            btnLight.setChecked(true);
        } else if (currentTheme == ThemeManager.MODE_DARK) {
            btnDark.setChecked(true);
        } else if (currentTheme == ThemeManager.MODE_SYSTEM) {
            btnSystem.setChecked(true);
        }

        // Обработчик переключения темы
        toggleGroup.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() {
            @Override
            public void onButtonChecked(MaterialButtonToggleGroup group, int checkedId, boolean isChecked) {
                if (isChecked) {
                    if (checkedId == R.id.btnLight) {
                        switchTheme(ThemeManager.MODE_LIGHT, "Светлая тема");
                    } else if (checkedId == R.id.btnDark) {
                        switchTheme(ThemeManager.MODE_DARK, "Темная тема");
                    } else if (checkedId == R.id.btnSystem) {
                        switchTheme(ThemeManager.MODE_SYSTEM, "Системная тема");
                    }
                }
            }
        });
    }

    private void switchTheme(int themeMode, String message) {
        // Сохраняем выбор
        ThemeManager.saveThemeMode(this, themeMode);

        // Показываем уведомление
        Toast.makeText(this, message + " (сохранено)", Toast.LENGTH_SHORT).show();

        // Перезапускаем активность для применения темы
        recreate();
    }

    private void setupExampleButton() {
        btnExample.setOnClickListener(v -> {
            String themeName = ThemeManager.getThemeName(this);
            String actualTheme = ThemeManager.isDarkTheme(this) ? "Темная" : "Светлая";
            Toast.makeText(this,
                    "Выбранная тема: " + themeName + "\nФактическая тема: " + actualTheme,
                    Toast.LENGTH_LONG).show();
        });
    }
}