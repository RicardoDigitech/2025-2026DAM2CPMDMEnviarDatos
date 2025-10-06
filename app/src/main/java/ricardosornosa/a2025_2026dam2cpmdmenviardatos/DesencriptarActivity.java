package ricardosornosa.a2025_2026dam2cpmdmenviardatos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ricardosornosa.a2025_2026dam2cpmdmenviardatos.models.UsuarioModel;

public class DesencriptarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desencriptar);

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        if (bundle != null) {
            //String email = bundle.getString("MAIL");
            //String password = bundle.getString("PASS");
            UsuarioModel u =
                    (UsuarioModel)
                            bundle.getSerializable("USER");
            Toast.makeText(
                    this,
                    u.toString(),
                    Toast.LENGTH_LONG).show();
        }
    }
}