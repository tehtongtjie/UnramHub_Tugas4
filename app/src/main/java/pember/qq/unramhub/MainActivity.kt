package pember.qq.unramhub


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import pember.qq.unramhub.data.database.DatabaseHelper
import pember.qq.unramhub.ui.adapter.ReportAdapter
import pember.qq.unramhub.ui.input.InputActivity

class MainActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper
    lateinit var recyclerView: RecyclerView
    lateinit var adapter: ReportAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val btnTambah = findViewById<Button>(R.id.btnTambah)
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        btnTambah.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        val data = db.getAllReports()

        adapter = ReportAdapter(data)
        recyclerView.adapter = adapter
    }
}