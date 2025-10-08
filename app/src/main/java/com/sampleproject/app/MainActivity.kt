package com.sampleproject.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.sampleproject.app.adapters.TableAdapter
import com.sampleproject.app.databinding.ActivityMainBinding
import com.sampleproject.app.loginsection.LoginActivity
import com.sampleproject.app.models.OrderData


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    private lateinit var bottomNavigationView: BottomNavigationView
    private lateinit var fab: FloatingActionButton
    private lateinit var tableAdapter: TableAdapter
    private val orderList = mutableListOf<OrderData>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setHomeButtonEnabled(true)
        setToggle()
        setBottomNavigation()

        val recyclerView = findViewById<RecyclerView>(R.id.tableRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

//        val orderList = listOf(
//            OrderData("John Doe", "New York", "Credit Card", "Paid", "#10001"),
//            OrderData("Sarah Khan", "Delhi", "UPI", "Pending", "#10002"),
//            OrderData("Ali Raza", "Mumbai", "Cash", "Paid", "#10003"),
//            OrderData("Emily Smith", "London", "Debit Card", "Paid", "#10004"),
//            OrderData("David Lee", "Toronto", "Net Banking", "Failed", "#10005"),
//            OrderData("Maya Patel", "Ahmedabad", "Credit Card", "Paid", "#10006"),
//            OrderData("Omar Sheikh", "Dubai", "Cash", "Pending", "#10007"),
//            OrderData("Hannah Brown", "Sydney", "UPI", "Paid", "#10008"),
//            OrderData("Liam Johnson", "California", "Debit Card", "Pending", "#10009"),
//            OrderData("Noah Williams", "New York", "Cash", "Paid", "#10010"),
//            OrderData("Sophia Garcia", "Madrid", "Credit Card", "Failed", "#10011"),
//            OrderData("Isabella Martinez", "Barcelona", "UPI", "Paid", "#10012"),
//            OrderData("Mason Clark", "Houston", "Net Banking", "Paid", "#10013"),
//            OrderData("Amelia Lewis", "Berlin", "Debit Card", "Pending", "#10014"),
//            OrderData("Ethan Walker", "Tokyo", "Credit Card", "Paid", "#10015"),
//            OrderData("Olivia Hall", "Paris", "Cash", "Paid", "#10016"),
//            OrderData("Lucas Young", "Rome", "Net Banking", "Pending", "#10017"),
//            OrderData("Mila Allen", "Chennai", "UPI", "Paid", "#10018"),
//            OrderData("Benjamin Scott", "Hyderabad", "Credit Card", "Failed", "#10019"),
//            OrderData("Charlotte King", "Singapore", "Debit Card", "Paid", "#10020"),
//            OrderData("Elijah Adams", "Kolkata", "UPI", "Pending", "#10021"),
//            OrderData("Ava Perez", "Bangalore", "Cash", "Paid", "#10022"),
//            OrderData("James Rivera", "Los Angeles", "Credit Card", "Paid", "#10023"),
//            OrderData("Mia Baker", "Pune", "Net Banking", "Pending", "#10024"),
//            OrderData("William Turner", "Melbourne", "Debit Card", "Paid", "#10025"),
//            OrderData("Harper Collins", "Lucknow", "UPI", "Paid", "#10026"),
//            OrderData("Henry Stewart", "Jaipur", "Cash", "Pending", "#10027"),
//            OrderData("Evelyn Morris", "Dubai", "Credit Card", "Paid", "#10028"),
//            OrderData("Alexander Rogers", "Delhi", "Debit Card", "Failed", "#10029"),
//            OrderData("Ella Cook", "Indore", "Net Banking", "Paid", "#10030"),
//            OrderData("Daniel Murphy", "Tokyo", "Credit Card", "Paid", "#10031"),
//            OrderData("Scarlett Gray", "New York", "UPI", "Pending", "#10032"),
//            OrderData("Matthew Ross", "Chandigarh", "Cash", "Paid", "#10033"),
//            OrderData("Abigail Price", "Paris", "Debit Card", "Paid", "#10034"),
//            OrderData("Sebastian Cox", "London", "Credit Card", "Pending", "#10035"),
//            OrderData("Emily Ward", "Kochi", "UPI", "Paid", "#10036"),
//            OrderData("Jack Long", "Hyderabad", "Net Banking", "Paid", "#10037"),
//            OrderData("Victoria Hughes", "Mumbai", "Cash", "Paid", "#10038"),
//            OrderData("Carter Foster", "Bangalore", "Credit Card", "Pending", "#10039"),
//            OrderData("Luna Howard", "Delhi", "UPI", "Failed", "#10040"),
//            OrderData("Grayson Bell", "Kolkata", "Net Banking", "Paid", "#10041"),
//            OrderData("Ella Perez", "Pune", "Debit Card", "Paid", "#10042"),
//            OrderData("Wyatt Reed", "Jaipur", "Credit Card", "Pending", "#10043"),
//            OrderData("Chloe Ward", "Ahmedabad", "UPI", "Paid", "#10044"),
//            OrderData("Logan Brooks", "London", "Cash", "Paid", "#10045"),
//            OrderData("Avery Bennett", "Lucknow", "Credit Card", "Pending", "#10046"),
//            OrderData("Nathan Wood", "Indore", "UPI", "Paid", "#10047"),
//            OrderData("Zoe Parker", "New York", "Net Banking", "Paid", "#10048"),
//            OrderData("Leo Jenkins", "Delhi", "Cash", "Paid", "#10049"),
//            OrderData("Grace Cooper", "Mumbai", "Debit Card", "Paid", "#10050")
//        )


        tableAdapter = TableAdapter(orderList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = tableAdapter


        val createOrderLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val newOrder = OrderData(
                        data.getStringExtra("order_name") ?: "",
                        data.getStringExtra("order_address") ?: "",
                        data.getStringExtra("order_payment") ?: "",
                        data.getStringExtra("order_status") ?: "",
                        data.getStringExtra("order_id") ?: ""
                    )
                    orderList.add(newOrder)
                    tableAdapter.notifyItemInserted(orderList.size - 1)
                    recyclerView.scrollToPosition(orderList.size - 1)
                }
            }
        }


        fab = findViewById(R.id.fab)

        fab.setOnClickListener {
            val intent = Intent(this, CreateOrderActivity::class.java)
            createOrderLauncher.launch(intent)
        }

    }

    private fun setBottomNavigation() {
        bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_category -> {
                    Toast.makeText(this, "Orders Clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_wishlist -> {
                    Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    val intent = Intent(this,LoginActivity::class.java)
                    startActivity(intent)
                    true
                }

                else -> false
            }
            }
    }

    private fun setToggle() {
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.nav_open,
            R.string.nav_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
    }
}