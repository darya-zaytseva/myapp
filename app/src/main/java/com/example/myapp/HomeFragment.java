package com.example.myapp;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
/**
 * Фрагмент для отображения домашней страницы приложения.
 * Содержит интерактивные элементы: изображение, кнопки для смены изображения
 * и показа приветственных сообщений.
 */
public class HomeFragment extends Fragment {
    private ImageView imageView;
    private Button changeImageButton;
    private Button showToastButton;
    private int currentImageIndex = 0;
    /**
     * Массив ресурсов изображений для циклического переключения.
     * Содержит системные drawable ресурсы Android.
     */
    private final int[] imageResources = {
            android.R.drawable.ic_dialog_info,
            android.R.drawable.ic_dialog_email,
            android.R.drawable.ic_dialog_map,
            android.R.drawable.ic_dialog_dialer
    };
    /**
     * Создает и возвращает иерархию представлений фрагмента.
     * Инициализирует все UI элементы и устанавливает обработчики событий.
     *
     * @param inflater объект для разворачивания XML макета в объекты View
     * @param container родительское представление для размещения элементов интерфейса
     * @param savedInstanceState сохраненное состояние фрагмента
     * @return корневое представление иерархии интерфейса фрагмента
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        initializeViews(view);
        setupButtonListeners();
        return view;
    }
    /**
     * Инициализирует все элементы пользовательского интерфейса фрагмента.
     * Находит View элементы по их идентификаторам и устанавливает начальное изображение.
     *
     * @param view корневое представление, содержащее все элементы интерфейса
     */
    private void initializeViews(View view) {
        imageView = view.findViewById(R.id.image_view);
        changeImageButton = view.findViewById(R.id.btn_change_image);
        showToastButton = view.findViewById(R.id.btn_show_toast);
        // Установка начального изображения
        imageView.setImageResource(imageResources[currentImageIndex]);
    }
    /**
     * Настраивает обработчики событий для всех кнопок фрагмента.
     * Привязывает методы-обработчики к событиям нажатия на кнопки.
     */
    private void setupButtonListeners() {
        changeImageButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Обрабатывает нажатие на кнопку смены изображения.
             * Циклически переключает изображения в массиве ресурсов.
             *
             * @param v View кнопки, на которую было произведено нажатие
             */
            @Override
            public void onClick(View v) {
                changeImage();
            }
        });
        showToastButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Обрабатывает нажатие на кнопку показа приветствия.
             * Отображает тост-сообщение с приветственным текстом.
             *
             * @param v View кнопки, на которую было произведено нажатие
             */
            @Override
            public void onClick(View v) {
                showToastMessage();
            }
        });
    }
    /**
     * Циклически переключает изображение в ImageView.
     * Увеличивает индекс текущего изображения и обновляет ImageView.
     * Показывает тост-уведомление с номером текущего изображения.
     */
    private void changeImage() {
        currentImageIndex = (currentImageIndex + 1) % imageResources.length;
        imageView.setImageResource(imageResources[currentImageIndex]);
        Toast.makeText(getActivity(), "Изображение изменено на " + (currentImageIndex + 1),
                Toast.LENGTH_SHORT).show();
    }
    /**
     * Отображает приветственное сообщение в виде тост-уведомления.
     * Сообщение отображается в течение длительного времени (LENGTH_LONG).
     */
    private void showToastMessage() {
        Toast.makeText(getActivity(), "Добро пожаловать в наше приложение!",
                Toast.LENGTH_LONG).show();
    }
}