package com.aulasandroid.gestaoestado.juros

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aulasandroid.gestaoestado.calculos.calcularJuros
import com.aulasandroid.gestaoestado.calculos.calcularMontante

class JurosSreenViewModel: ViewModel() {
    private  val _capitalState = MutableLiveData<String>()
    val capital: LiveData<String> = _capitalState

    private  val _taxaState = MutableLiveData<String>()
    val taxa: LiveData<String> = _taxaState

    private  val _tempoState = MutableLiveData<String>()
    val tempo: LiveData<String> = _tempoState

    private  val _jurosState = MutableLiveData<Double>()
    val juros: LiveData<Double> = _jurosState

    private  val _montateState = MutableLiveData<Double>()
    val montate: LiveData<Double> = _montateState


    // funçoes para converter uma variavel
    fun onCapitalCharget(novoCapital: String) {
        _capitalState.value = novoCapital
    }

    fun onTaxaCharget(novoCapital: String) {
        _taxaState.value = novoCapital
    }
    fun onTempoChaget(novoCapital: String) {
        _tempoState.value = novoCapital
    }
    fun onJurosChaget() {
        _jurosState.value = calcularJuros(
            capital = _capitalState.value!!.toDouble(),
            taxa = _taxaState.value!!.toDouble(),
            tempo = _tempoState.value!!.toDouble()
        )
    }
    fun onMontateChaget() {
        _montateState.value = calcularMontante(
            capital = _capitalState.value!!.toDouble(),
            juros = _jurosState.value!!
        )
    }

}