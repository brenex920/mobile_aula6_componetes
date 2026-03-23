package com.aulasandroid.gestaoestado.juros


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.gestaoestado.calculos.calcularJuros
import com.aulasandroid.gestaoestado.calculos.calcularMontante
import com.aulasandroid.gestaoestado.components.CAixaDeEntrada
import com.aulasandroid.gestaoestado.components.CardResult





@Composable
fun JurosScreen(
    modifier: Modifier = Modifier,
    jurosSreenViewModel: JurosSreenViewModel
) {
    val corTema = Color(136, 38, 199, 255)
//    var capital by remember {
//        mutableStateOf("")
//    }
    val capital by jurosSreenViewModel.capital.observeAsState(initial = "")
    val tempo by jurosSreenViewModel.tempo.observeAsState(initial = "")
    val taxa by jurosSreenViewModel.taxa.observeAsState(initial = "")

    val juros by jurosSreenViewModel.juros.observeAsState(initial = 0.0)

    val montante by jurosSreenViewModel.montate.observeAsState(initial = 0.0)

//    var taxa by remember {
//        mutableStateOf("")
//    }
//
//    var tempo by remember {
//        mutableStateOf("")
//    }
//
//    var juros by remember {
//        mutableDoubleStateOf(0.0)
//    }
//
//    var montante by remember {
//        mutableDoubleStateOf(0.0)
//    }

    Column (
        modifier = modifier.fillMaxSize(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .height(100.dp)
                    .background(color = Color(136, 38, 199, 255))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Calculadora Juros Simples",
                    fontSize = 24.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 32.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = (-30).dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF9F6F6)
                    ),
                    elevation = CardDefaults.cardElevation(4.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                        ,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Dados do investimento",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

//                        OutlinedTextField(
//                            value = capital,
//                            onValueChange = { capital = it },
//                            modifier = Modifier.fillMaxWidth(),
//                            label = { Text(text = "Valor investimento") },
//                            placeholder = { Text(text = "Quanto deseja investir?") },
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
//                        )
                        CAixaDeEntrada(
                            label = "valor Investimento",
                            placeholder = "Quanto deseja investir",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier,
                            value = capital,
                            atualizarValor = {
                                    jurosSreenViewModel.onCapitalCharget(it)
                            },
                            corTema = corTema
                        )

                        CAixaDeEntrada(
                            label = "Taxa de juros mensal",
                            placeholder = "Qaul taxa de juros mensal",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier,
                            value = taxa,
                            atualizarValor = {
                                jurosSreenViewModel.onTaxaCharget(it)
                            },
                            corTema = corTema
                        )


                        CAixaDeEntrada(
                            label = "Periodo em meses",
                            placeholder = "Quanto o tempo em meses?",
                            keyboardType = KeyboardType.Decimal,
                            modifier = Modifier,
                            value = tempo,
                            atualizarValor = {
                                jurosSreenViewModel.onTempoChaget(it)
                            },
                            corTema = corTema
                        )

                        Button(
                            onClick = {
                                jurosSreenViewModel.onJurosChaget()
                                jurosSreenViewModel.onMontateChaget()
                            },
                            modifier = Modifier.fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text(
                                text = "CALCULAR",
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }


//                Card(
//                    modifier = Modifier.fillMaxWidth(),
//                    colors = CardDefaults.cardColors(
//                        containerColor = Color(0xFF329F6B)
//                    ),
//                    elevation = CardDefaults.cardElevation(4.dp)
//                ) {
//                    Column (
//                        verticalArrangement = Arrangement.spacedBy(16.dp),
//                        modifier = Modifier.fillMaxWidth()
//                            .padding(24.dp)
//                    ) {
//                        Text(
//                            text = "Resultado",
//                            fontWeight = FontWeight.Bold,
//                            color = Color.White,
//                            fontSize = 28.sp,
//                            textAlign = TextAlign.Start
//                        )
//
//                        Row(
//                            modifier = Modifier.fillMaxWidth(),
//                            horizontalArrangement = Arrangement.spacedBy(16.dp)
//                        ) {
//                            Text(
//                                text = "Juros",
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White,
//                                fontSize = 24.sp,
//                                textAlign = TextAlign.Start
//                            )
//
//                            Text(
//                                text = "$juros",
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White,
//                                fontSize = 24.sp
//                            )
//                        }
//
//
//                        Row(
//                            modifier = Modifier.fillMaxWidth(),
//                            horizontalArrangement = Arrangement.spacedBy(16.dp)
//                        ) {
//                            Text(
//                                text = "Montante",
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White,
//                                fontSize = 24.sp,
//                                textAlign = TextAlign.Start
//                            )
//
//                            Text(
//                                text = "$montante",
//                                fontWeight = FontWeight.Bold,
//                                color = Color.White,
//                                fontSize = 24.sp
//                            )
//                        }
//                    }

                CardResult(juros = juros, montante = montante)
            }
        }
    }
}