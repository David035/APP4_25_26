package athleat.firebase.app4_25_26;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    private EditText etNum1;
    private EditText etNum2;
    private TextView tvResults;

    private CheckBox cbSum;
    private CheckBox cbSub;
    private CheckBox cbMul;
    private CheckBox cbDiv;
    private CheckBox cbPow;
    private CheckBox cbMod;
    private CheckBox cbComb;
    private CheckBox cbRoot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResults = findViewById(R.id.tvResults);

        cbSum = findViewById(R.id.cbSum);
        cbSub = findViewById(R.id.cbSub);
        cbMul = findViewById(R.id.cbMul);
        cbDiv = findViewById(R.id.cbDiv);
        cbPow = findViewById(R.id.cbPow);
        cbMod = findViewById(R.id.cbMod);
        cbComb = findViewById(R.id.cbComb);
        cbRoot = findViewById(R.id.cbRoot);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnClear = findViewById(R.id.btnClear);
        Button btnExit = findViewById(R.id.btnExit);

        // Executa totes les operacions marcades i mostra cada resultat en una línia.
        btnCalculate.setOnClickListener(v -> calculateSelectedOperations());
        // Deixa la pantalla neta, incloent camps, resultats i CheckBox.
        btnClear.setOnClickListener(v -> clearScreen());
        // Tanca l'app quan l'usuari prem Sortir.
        btnExit.setOnClickListener(v -> finishAffinity());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calculateSelectedOperations() {
        String num1Text = etNum1.getText().toString().trim();
        String num2Text = etNum2.getText().toString().trim();

        etNum1.setError(null);
        etNum2.setError(null);

        if (num1Text.isEmpty() || num2Text.isEmpty()) {
            showInputError(getString(R.string.error_empty));
            return;
        }

        if (!OperationCalculator.isValidSignedFiveDigitNumber(num1Text)
                || !OperationCalculator.isValidSignedFiveDigitNumber(num2Text)) {
            showInputError(getString(R.string.error_digits));
            return;
        }

        if (!isAnyOperationSelected()) {
            Toast.makeText(this, getString(R.string.error_checkbox), Toast.LENGTH_SHORT).show();
            return;
        }

        int n1 = Integer.parseInt(num1Text);
        int n2 = Integer.parseInt(num2Text);
        StringBuilder output = new StringBuilder();

        if (cbSum.isChecked()) {
            output.append("a) Suma: ").append(n1 + n2).append('\n');
        }
        if (cbSub.isChecked()) {
            output.append("b) Resta: ").append(n1 - n2).append('\n');
        }
        if (cbMul.isChecked()) {
            output.append("c) Multiplicacio: ").append(n1 * n2).append('\n');
        }
        if (cbDiv.isChecked()) {
            if (n2 == 0) {
                output.append("d) Divisio: Error (no es pot dividir per 0)").append('\n');
            } else {
                double div = (double) n1 / n2;
                output.append("d) Divisio: ").append(OperationCalculator.formatDouble(div)).append('\n');
            }
        }
        if (cbPow.isChecked()) {
            double pow = Math.pow(n1, n2);
            output.append("e) Potencia: ").append(OperationCalculator.formatDouble(pow)).append('\n');
        }
        if (cbMod.isChecked()) {
            if (n2 == 0) {
                output.append("f) Modul: Error (modul per 0 no valid)").append('\n');
            } else {
                output.append("f) Modul: ").append(n1 % n2).append('\n');
            }
        }
        if (cbComb.isChecked()) {
            try {
                BigInteger comb = OperationCalculator.combinations(n1, n2);
                output.append("g) Combinacions (nCr): ").append(comb).append('\n');
            } catch (IllegalArgumentException ex) {
                output.append("g) Combinacions: Error (").append(ex.getMessage()).append(")").append('\n');
            }
        }
        if (cbRoot.isChecked()) {
            if (n1 < 0) {
                output.append("h) Arrel: Error (numero 1 negatiu)").append('\n');
            } else {
                output.append("h) Arrel numero 1: ")
                        .append(OperationCalculator.formatDouble(Math.sqrt(n1)))
                        .append('\n');
            }
        }

        tvResults.setText(output.toString().trim());
    }

    private void clearScreen() {
        etNum1.setText("");
        etNum2.setText("");
        etNum1.setError(null);
        etNum2.setError(null);

        cbSum.setChecked(false);
        cbSub.setChecked(false);
        cbMul.setChecked(false);
        cbDiv.setChecked(false);
        cbPow.setChecked(false);
        cbMod.setChecked(false);
        cbComb.setChecked(false);
        cbRoot.setChecked(false);

        tvResults.setText("");
    }

    private boolean isAnyOperationSelected() {
        return cbSum.isChecked() || cbSub.isChecked() || cbMul.isChecked() || cbDiv.isChecked()
                || cbPow.isChecked() || cbMod.isChecked() || cbComb.isChecked() || cbRoot.isChecked();
    }

    private void showInputError(String message) {
        etNum1.setError(message);
        etNum2.setError(message);
        tvResults.setText("");
    }
}