package com.bitcode.a05_02_2026_fragments_demo_1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class CurrencyConversionFragment : Fragment() {
    private lateinit var txtConvertedCurrencyView: TextView
    private lateinit var edtCurrency: EditText
    private lateinit var btnConvert: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val currencyFragmentView: View = inflater
            .inflate(
                R.layout.currency_conversion_fragment,
                null
            )
        initializeViews(currencyFragmentView)
        return currencyFragmentView
    }

    fun initializeViews(view : View){
        txtConvertedCurrencyView = view.findViewById(R.id.txtConvertedCurrencyView)
        edtCurrency = view.findViewById(R.id.edtCurrency)
        btnConvert = view.findViewById(R.id.btnConvert)
        btnConvert.setOnClickListener {
            val currencyValue : Double = edtCurrency.text.toString().toDouble()
            txtConvertedCurrencyView.text = "$  " + currencyValue * 93.53
        }
    }
}