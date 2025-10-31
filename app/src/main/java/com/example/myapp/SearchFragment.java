package com.example.myapp;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/**
 * Фрагмент для настройки параметров приложения.
 * Содержит переключатели для уведомлений и темы, а также ползунки для громкости и яркости.
 * Предоставляет пользователю интерактивный интерфейс для персонализации приложения.
 */
public class SearchFragment extends Fragment {
    private Switch switchNotifications;
    private Switch switchTheme;
    private SeekBar seekBarVolume;
    private SeekBar seekBarBrightness;
    private TextView tvVolumeValue;
    private TextView tvBrightnessValue;
    /**
     * Создает пользовательский интерфейс фрагмента настроек.
     * Инициализирует все элементы управления и настраивает обработчики событий.
     *
     * @param inflater объект для разворачивания XML макета
     * @param container контейнер для размещения элементов интерфейса
     * @param savedInstanceState сохраненное состояние фрагмента
     * @return корневое представление иерархии интерфейса настроек
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        initializeSettingsViews(view);
        setupSwitchListeners();
        setupSeekBarListeners();

        return view;
    }
    /**
     * Инициализирует все элементы управления настройками.
     * Находит View элементы по идентификаторам и присваивает их переменным класса.
     *
     * @param view корневое представление, содержащее элементы управления настройками
     */
    private void initializeSettingsViews(View view) {
        switchNotifications = view.findViewById(R.id.switch_notifications);
        switchTheme = view.findViewById(R.id.switch_theme);
        seekBarVolume = view.findViewById(R.id.seekbar_volume);
        seekBarBrightness = view.findViewById(R.id.seekbar_brightness);
        tvVolumeValue = view.findViewById(R.id.tv_volume_value);
        tvBrightnessValue = view.findViewById(R.id.tv_brightness_value);
    }
    /**
     * Настраивает обработчики событий для переключателей (Switch).
     * Отслеживает изменения состояния переключателей и показывает соответствующие уведомления.
     */
    private void setupSwitchListeners() {
        switchNotifications.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            /**
             * Вызывается при изменении состояния переключателя уведомлений.
             * Показывает тост-уведомление о текущем состоянии уведомлений.
             *
             * @param buttonView переключатель, состояние которого изменилось
             * @param isChecked новое состояние переключателя (включен/выключен)
             */
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String message = isChecked ? "Уведомления включены" : "Уведомления выключены";
                Toast.makeText(getActivity(), message, Toast.LENGTH_SHORT).show();
            }
        });
        switchTheme.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            /**
             * Вызывается при изменении состояния переключателя темы оформления.
             * Показывает тост-уведомление о выбранной теме.
             *
             * @param buttonView переключатель, состояние которого изменилось
             * @param isChecked новое состояние переключателя (темная/светлая тема)
             */
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String message = isChecked ? "Тёмная тема включена" : "Светлая тема включена";
                Toast.makeText(getActivity(), message, Toast.LENGTH_SHORT).show();
            }
        });
    }
    /**
     * Настраивает обработчики событий для ползунков (SeekBar).
     * Обрабатывает изменения позиции ползунков и обновляет отображаемые значения.
     */
    private void setupSeekBarListeners() {
        seekBarVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            /**
             * Вызывается при изменении позиции ползунка громкости.
             * Обновляет текстовое отображение текущего значения громкости в процентах.
             *
             * @param seekBar ползунок, позиция которого изменилась
             * @param progress текущее значение позиции (0-100)
             * @param fromUser true если изменение вызвано пользователем, false если программно
             */
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvVolumeValue.setText("Громкость: " + progress + "%");
            }
            /**
             * Вызывается когда пользователь начинает перемещать ползунок.
             * Может использоваться для дополнительной логики при начале взаимодействия.
             *
             * @param seekBar ползунок, с которым взаимодействует пользователь
             */
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Дополнительная логика при начале перемещения ползунка
            }
            /**
             * Вызывается когда пользователь заканчивает перемещение ползунка.
             * Показывает уведомление с установленным значением громкости.
             *
             * @param seekBar ползунок, с которым взаимодействовал пользователь
             */
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(getActivity(), "Громкость установлена: " +
                        seekBar.getProgress() + "%", Toast.LENGTH_SHORT).show();
            }
        });
        seekBarBrightness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            /**
             * Вызывается при изменении позиции ползунка яркости.
             * Обновляет текстовое отображение текущего значения яркости в процентах.
             *
             * @param seekBar ползунок, позиция которого изменилась
             * @param progress текущее значение позиции (0-100)
             * @param fromUser true если изменение вызвано пользователем, false если программно
             */
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvBrightnessValue.setText("Яркость: " + progress + "%");
            }
            /**
             * Вызывается когда пользователь начинает перемещать ползунок яркости.
             * Может использоваться для дополнительной логики при начале взаимодействия.
             *
             * @param seekBar ползунок, с которым взаимодействует пользователь
             */
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Дополнительная логика при начале перемещения ползунка
            }
            /**
             * Вызывается когда пользователь заканчивает перемещение ползунка яркости.
             * Показывает уведомление с установленным значением яркости.
             *
             * @param seekBar ползунок, с которым взаимодействовал пользователь
             */
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(getActivity(), "Яркость установлена: " +
                        seekBar.getProgress() + "%", Toast.LENGTH_SHORT).show();
            }
        });
    }
}