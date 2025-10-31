package com.example.myapp;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import com.google.android.material.bottomnavigation.BottomNavigationView;
/**
 * Главная активность приложения, содержащая навигацию между фрагментами
 * через BottomNavigationView. Управляет отображением различных экранов приложения
 * и обработкой навигационных событий.
 */
public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    private long backPressedTime;
    /**
     * Вызывается при создании активности. Инициализирует пользовательский интерфейс,
     * настраивает навигацию и загружает начальный фрагмент.
     *
     * @param savedInstanceState объект Bundle, содержащий состояние активности,
     * если она была пересоздана
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(navListener);
        // Загрузка первого фрагмента при запуске
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
            bottomNavigationView.setSelectedItemId(R.id.nav_home);
        }
    }
    /**
     * Слушатель для обработки выбора пунктов нижней навигационной панели.
     * Заменяет текущий фрагмент в контейнере на выбранный пользователем.
     */
    private BottomNavigationView.OnNavigationItemSelectedListener navListener =
            new BottomNavigationView.OnNavigationItemSelectedListener() {
                /**
                 * Вызывается при выборе пункта в нижней навигационной панели.
                 * Определяет какой фрагмент должен быть отображен на основе выбранного пункта меню.
                 *
                 * @param item выбранный пункт меню навигации
                 * @return true если событие было обработано, false в противном случае
                 */
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment selectedFragment = null;
                    int itemId = item.getItemId();
                    if (itemId == R.id.nav_home) {
                        selectedFragment = new HomeFragment();
                    } else if (itemId == R.id.nav_search) {
                        selectedFragment = new SearchFragment();
                    } else if (itemId == R.id.nav_profile) {
                        selectedFragment = new ProfileFragment();
                    }
                    if (selectedFragment != null) {
                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.fragment_container, selectedFragment)
                                .commit();
                        return true;
                    }
                    return false;
                }
            };
    /**
     * Обрабатывает нажатие системной кнопки "Назад".
     * Реализует двойное нажатие для выхода из приложения с подтверждением.
     * При первом нажатии показывает уведомление, при втором - завершает активность.
     */
    @Override
    public void onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            super.onBackPressed();
            finish();
        } else {
            Toast.makeText(this, "Нажмите еще раз для выхода", Toast.LENGTH_SHORT).show();
        }
        backPressedTime = System.currentTimeMillis();
    }
}