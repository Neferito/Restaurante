package cl.nmunoz.android.restaurant

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    //1. Precio de platos.
    private val PRECIO_PASTEL_CHOCLO = 12000
    private val PRECIO_CAZUELA = 10000


    //2.Inicializar mas tarde
    private lateinit var etCantidadChoclo: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvCostoTotalChoclo: TextView
    private lateinit var tvCostoTotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var tvTotalPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var switchPropina: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //3.Inicializar las variables (layout)
        etCantidadChoclo = findViewById(R.id.editTextNumber)
        etCantidadCazuela = findViewById(R.id.editTextNumber2)
        tvCostoTotalChoclo = findViewById(R.id.CostoTotalChoclo)
        tvCostoTotalCazuela = findViewById(R.id.CostoTotalCazuela)
        tvTotalComida = findViewById(R.id.total_comida)
        tvTotalPropina = findViewById(R.id.total_propina)
        tvTotalFinal = findViewById(R.id.total_final)
        switchPropina = findViewById(R.id.switch1)

        setupListeners()
    }

    private fun setupListeners() {
        //4. Listener Pastel de Choclo y actualizar datos en tiempo real
        etCantidadChoclo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateTotals()
            }
        })

        //5. Listener Cazuela ya ctualizar datos en tiempo real
        etCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateTotals()
            }
        })

        //6. Listener para el switch de propina(activado o desactivado)
        switchPropina.setOnCheckedChangeListener { _, _ ->
            updateTotals()
        }
    }

    private fun updateTotals() {
        // convertir el tex a INT
        val cantidadChoclo = etCantidadChoclo.text.toString().toIntOrNull() ?: 0
        val cantidadCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0


        val costoChoclo = cantidadChoclo * PRECIO_PASTEL_CHOCLO
        val costoCazuela = cantidadCazuela * PRECIO_CAZUELA
        tvCostoTotalChoclo.text = "$${costoChoclo}.-"
        tvCostoTotalCazuela.text = "$${costoCazuela}.-"


        val totalComida = costoChoclo + costoCazuela
        tvTotalComida.text = "$${totalComida}.-"

        // Calcular la propina si el switch está activado
        val propina = if (switchPropina.isChecked) {
            (totalComida * 0.10).toInt()
        } else {
            0
        }
        tvTotalPropina.text = "$${propina}.-"

        // Calcular el total final
        val totalFinal = totalComida + propina
        tvTotalFinal.text = "$${totalFinal}.-"
    }
}