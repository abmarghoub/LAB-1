package ma.ens.app

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var nom: EditText? = null
    private var prenom: EditText? = null
    private var ville: Spinner? = null

    private var f: RadioButton? = null

    private var m: RadioButton? = null
    private var bn: Button? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nom = findViewById<EditText?>(R.id.nom)
        prenom = findViewById<EditText?>(R.id.prenom)
        ville = findViewById<Spinner?>(R.id.ville)
        f = findViewById<RadioButton?>(R.id.f)
        m = findViewById<RadioButton?>(R.id.m)

        bn = findViewById<Button?>(R.id.bn)

        bn!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(
                    this@MainActivity,
                    nom!!.getText()
                        .toString() + " " + prenom!!.getText() + " " + ville!!.getSelectedItem(),
                    Toast.LENGTH_LONG
                ).show()
                Log.d(
                    "ENS",
                    nom!!.getText()
                        .toString() + " " + prenom!!.getText() + " " + ville!!.getSelectedItem()
                )
            }
        })
    }
}