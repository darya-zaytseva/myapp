package com.example.myapp;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
/**
 * Фрагмент для управления профилем пользователя.
 * Содержит форму ввода данных пользователя с валидацией и возможностью сохранения.
 * Включает поля для имени, email, выбора пола и соглашений.
 */
public class ProfileFragment extends Fragment {
    private EditText etName;
    private EditText etEmail;
    private RadioGroup radioGroupGender;
    private CheckBox checkBoxTerms;
    private CheckBox checkBoxNewsletter;
    private Button btnSave;
    /**
     * Создает пользовательский интерфейс фрагмента профиля.
     * Инициализирует все элементы формы и настраивает обработчики событий.
     *
     * @param inflater объект для разворачивания XML макета
     * @param container контейнер для размещения элементов интерфейса
     * @param savedInstanceState сохраненное состояние фрагмента
     * @return корневое представление интерфейса фрагмента
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        initializeFormElements(view);
        setupCheckBoxListeners();
        setupSaveButtonListener();
        return view;
    }
    /**
     * Инициализирует все элементы формы профиля.
     * Находит View элементы по идентификаторам и устанавливает начальное состояние кнопки сохранения.
     *
     * @param view корневое представление, содержащее элементы формы
     */
    private void initializeFormElements(View view) {
        etName = view.findViewById(R.id.et_name);
        etEmail = view.findViewById(R.id.et_email);
        radioGroupGender = view.findViewById(R.id.radio_group_gender);
        checkBoxTerms = view.findViewById(R.id.checkbox_terms);
        checkBoxNewsletter = view.findViewById(R.id.checkbox_newsletter);
        btnSave = view.findViewById(R.id.btn_save);
        // Изначально кнопка сохранения неактивна
        btnSave.setEnabled(false);
    }
    /**
     * Настраивает слушатели изменений состояния для чекбоксов.
     * При изменении состояния любого чекбокса вызывает валидацию формы.
     */
    private void setupCheckBoxListeners() {
        CompoundButton.OnCheckedChangeListener checkBoxListener =
                new CompoundButton.OnCheckedChangeListener() {
                    /**
                     * Вызывается при изменении состояния чекбокса.
                     * Обновляет состояние кнопки сохранения на основе принятия условий.
                     *
                     * @param buttonView чекбокс, состояние которого изменилось
                     * @param isChecked новое состояние чекбокса
                     */
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        validateForm();
                    }
                };
        checkBoxTerms.setOnCheckedChangeListener(checkBoxListener);
        checkBoxNewsletter.setOnCheckedChangeListener(checkBoxListener);
    }
    /**
     * Настраивает слушатель нажатия для кнопки сохранения профиля.
     * При нажатии вызывает метод сохранения данных профиля.
     */
    private void setupSaveButtonListener() {
        btnSave.setOnClickListener(new View.OnClickListener() {
            /**
             * Обрабатывает нажатие на кнопку сохранения профиля.
             * Вызывает валидацию и сохранение данных формы.
             *
             * @param v View кнопки сохранения
             */
            @Override
            public void onClick(View v) {
                saveProfile();
            }
        });
    }
    /**
     * Проверяет состояние формы и активирует/деактивирует кнопку сохранения.
     * Кнопка становится активной только при принятии пользовательского соглашения.
     * Также изменяет прозрачность кнопки для визуальной индикации состояния.
     */
    private void validateForm() {
        boolean isTermsAccepted = checkBoxTerms.isChecked();
        btnSave.setEnabled(isTermsAccepted);
        if (isTermsAccepted) {
            btnSave.setAlpha(1.0f);
        } else {
            btnSave.setAlpha(0.5f);
        }
    }
    /**
     * Сохраняет данные профиля после успешной валидации.
     * Собирает данные из всех полей формы, форматирует сообщение
     * и отображает уведомление об успешном сохранении.
     */
    private void saveProfile() {
        if (validateFormInput()) {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String gender = getSelectedGender();
            boolean newsletterSubscribed = checkBoxNewsletter.isChecked();
            displaySaveConfirmation(name, email, gender, newsletterSubscribed);
        }
    }
    /**
     * Определяет выбранный пол пользователя из RadioGroup.
     *
     * @return строковое представление выбранного пола или пустую строку если ничего не выбрано
     */
    private String getSelectedGender() {
        String gender = "";
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == R.id.radio_male) {
            gender = "Мужской";
        } else if (selectedGenderId == R.id.radio_female) {
            gender = "Женский";
        }
        return gender;
    }
    /**
     * Отображает подтверждение успешного сохранения профиля.
     * Форматирует детализированное сообщение с всеми сохраненными данными.
     *
     * @param name имя пользователя
     * @param email email пользователя
     * @param gender выбранный пол
     * @param newsletterSubscribed статус подписки на рассылку
     */
    private void displaySaveConfirmation(String name, String email, String gender, boolean newsletterSubscribed) {
        String message = "Профиль успешно сохранен!\n\n" +
                "Имя: " + name + "\n" +
                "Email: " + email + "\n" +
                "Пол: " + gender + "\n" +
                "Рассылка: " + (newsletterSubscribed ? "Подписан" : "Не подписан");
        Toast.makeText(getActivity(), message, Toast.LENGTH_LONG).show();
    }
    /**
     * Проверяет корректность введенных данных в форме.
     * Выполняет проверку на заполненность полей, валидность email и выбор пола.
     *
     * @return true если все данные валидны, false если есть ошибки
     */
    private boolean validateFormInput() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        if (TextUtils.isEmpty(name)) {
            etName.setError("Введите имя");
            etName.requestFocus();
            return false;
        }
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Введите email");
            etEmail.requestFocus();
            return false;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Введите корректный email");
            etEmail.requestFocus();
            return false;
        }
        if (radioGroupGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(getActivity(), "Выберите пол", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
    /**
     * Сбрасывает форму профиля в исходное состояние.
     * Очищает все поля ввода, снимает выделения и деактивирует кнопку сохранения.
     */
    private void resetForm() {
        etName.setText("");
        etEmail.setText("");
        radioGroupGender.clearCheck();
        checkBoxTerms.setChecked(false);
        checkBoxNewsletter.setChecked(false);
        btnSave.setEnabled(false);
        btnSave.setAlpha(0.5f);
    }
}