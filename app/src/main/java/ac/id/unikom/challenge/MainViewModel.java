package ac.id.unikom.challenge;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {

    private final MutableLiveData<String> kilometer = new MutableLiveData<>();
    private final MutableLiveData<String> centimeter = new MutableLiveData<>();

    public LiveData<String> getKilometer() {
        return kilometer;
    }

    public LiveData<String> getCentimeter() {
        return centimeter;
    }

    public void calculateLength(String meterInput) {

        if (meterInput == null || meterInput.isEmpty()) {
            meterInput = "0";
        }

        try {
            double value = Double.parseDouble(meterInput);

            Meter meter = new Meter(value);

            kilometer.setValue(String.valueOf(meter.toKilometer()));
            centimeter.setValue(String.valueOf(meter.toCentimeter()));

        } catch (NumberFormatException e) {
            kilometer.setValue("0");
            centimeter.setValue("0");
        }
    }
}
