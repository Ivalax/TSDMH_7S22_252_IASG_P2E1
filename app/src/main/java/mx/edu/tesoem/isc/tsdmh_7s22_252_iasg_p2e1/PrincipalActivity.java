package mx.edu.tesoem.isc.tsdmh_7s22_252_iasg_p2e1;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.BreakIterator;

public class PrincipalActivity extends AppCompatActivity {
    TextView txtcal;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtcal = findViewById(R.id.txtcal);
    }
    int r1,r2,r3,r4,r5,r6,r7,r8,r9,r10,r11,r12,r13,r14,r15,resul;

    public void pre1(View v){
        if (v.getId() == R.id.p2rb2){
            r1=1;
        }else {
            r1=0;
        }
    }
    public void pre2(View v){
        if (v.getId() == R.id.p2p2rb2){
            r2=1;
        }else {
            r2=0;
        }
    }
    public void pre3(View v){
        if (v.getId() == R.id.p2p3rb1){
            r3=1;
        }else {
            r3=0;
        }
    }
    public void pre4(View v){
        if (v.getId() == R.id.p2p4rb1){
            r4=1;
        }else {
            r4=0;
        }
    }
    public void pre5(View v){
        if (v.getId() == R.id.p2p5rb2){
            r5=1;
        }else {
            r5=0;
        }
    }

    public void pre6(View v){
        if (v.getId() == R.id.p2p6rb1){
            r6=1;
        }else {
            r6=0;
        }
    }
    public void pre7(View v){
        if (v.getId() == R.id.p2p7rb1){
            r7=1;
        }else {
            r7=0;
        }
    }
    public void pre8(View v){
        if (v.getId() == R.id.p2p8rb1){
            r8=1;
        }else {
            r8=0;
        }
    }
    public void pre9(View v){
        if (v.getId() == R.id.p2p9rb1){
            r9=1;
        }else {
            r9=0;
        }
    }
    public void pre10(View v){
        if (v.getId() == R.id.p2p10rb2){
            r10=1;
        }else {
            r10=0;
        }
    }
    public void pre11(View v){
        if (v.getId() == R.id.p2p11rb1){
            r11=1;
        }else {
            r11=0;
        }
    }
    public void pre12(View v){
        if (v.getId() == R.id.p2p12rb1){
            r12=1;
        }else {
            r12=0;
        }
    }
    public void pre13(View v){
        if (v.getId() == R.id.p2p13rb1){
            r13=1;
        }else {
            r13=0;
        }
    }
    public void pre14(View v){
        if (v.getId() == R.id.p2p14rb2){
            r14=1;
        }else {
            r14=0;
        }
    }
    public void pre15(View v){
        if (v.getId() == R.id.p2p15rb2){
            r15=1;
        }else {
            r15=0;
        }
    }

    public void but(View v){
    resul=r1+r2+r3+r4+r5+r6+r7+r8+r9+r10+r11+r12+r13+r14+r15;
        txtcal.setText("Tu resultado es: " + resul);
    }
}