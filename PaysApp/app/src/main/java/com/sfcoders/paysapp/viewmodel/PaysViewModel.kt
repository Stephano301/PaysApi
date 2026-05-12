package com.sfcoders.paysapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sfcoders.paysapp.api.RetrofitInstance
import com.sfcoders.paysapp.model.Pays
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PaysViewModel : ViewModel() {

    private val _paysList = MutableStateFlow<List<Pays>>(emptyList())
    val paysList: StateFlow<List<Pays>> = _paysList

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _erreur = MutableStateFlow<String?>(null)
    val erreur: StateFlow<String?> = _erreur

    private val _succes = MutableStateFlow<String?>(null)
    val succes: StateFlow<String?> = _succes

    private val api = RetrofitInstance.api

    init { chargerPays() }

    fun chargerPays() {
        viewModelScope.launch {
            _loading.value = true
            try {
                _paysList.value = api.getPays()
                _erreur.value = null
            } catch (e: Exception) {
                _erreur.value = "Erreur de connexion : ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }

    fun ajouterPays(pays: Pays, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                api.createPays(pays)
                _succes.value = "Pays enregistré avec succès"
                chargerPays()
                onSuccess()
            } catch (e: Exception) {
                _erreur.value = "Erreur d'ajout : ${e.message}"
            }
        }
    }

    fun modifierPays(id: Int, pays: Pays, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                api.updatePays(id, pays)
                _succes.value = "Pays modifié avec succès"
                chargerPays()
                onSuccess()
            } catch (e: Exception) {
                _erreur.value = "Erreur de modification : ${e.message}"
            }
        }
    }

    fun supprimerPays(id: Int) {
        viewModelScope.launch {
            try {
                api.deletePays(id)
                _succes.value = "Pays supprimé avec succès"
                chargerPays()
            } catch (e: Exception) {
                _erreur.value = "Erreur de suppression : ${e.message}"
            }
        }
    }

    fun clearSucces() { _succes.value = null }
    fun clearErreur() { _erreur.value = null }
}