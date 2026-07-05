package id.ac.polbeng.akshaandestian.menuexample

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import id.ac.polbeng.akshaandestian.menuexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.myToolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.menuFile -> {
                showMessage("File Menu")
                return true
            }

            R.id.menuEdit -> {
                showMessage("Edit Menu")
                return true
            }

            R.id.menuHelp -> {
                showMessage("Help Menu")
                return true
            }

            R.id.menuExit -> {
                showMessage("Exit")
                finish()
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }

    private fun showMessage(message: String) {

        Snackbar.make(
            binding.rootLayout,
            message,
            Snackbar.LENGTH_LONG
        ).show()

    }
}