package com.misterwhite.iptvsmart.ui.account

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.misterwhite.iptvsmart.R
import com.misterwhite.iptvsmart.tr
import com.misterwhite.iptvsmart.data.account.Legal
import com.misterwhite.iptvsmart.ui.components.ZynoraLogo
import com.misterwhite.iptvsmart.ui.login.LoginField
import com.misterwhite.iptvsmart.ui.theme.IptvColors

/** Connexion ou création du compte Zynora, avant de saisir son fournisseur. */
@Composable
fun AccountScreen(viewModel: AccountViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showPassword by rememberSaveable { mutableStateOf(false) }
    val submit = {
        focusManager.clearFocus()
        viewModel.submit()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(IptvColors.screenGradient)
            .systemBarsPadding()
            .imePadding(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            ZynoraLogo(72.dp)
            Spacer(Modifier.height(12.dp))
            Text("Zynora", style = MaterialTheme.typography.headlineLarge, color = IptvColors.TextPrimary)
            Spacer(Modifier.height(8.dp))
            Text(
                text = when (state.mode) {
                    AccountMode.SIGN_IN -> tr(R.string.account_sign_in_hint)
                    AccountMode.SIGN_UP -> tr(R.string.account_sign_up_hint)
                    AccountMode.RESET -> tr(R.string.account_reset_hint)
                },
                style = MaterialTheme.typography.bodyMedium,
                color = IptvColors.TextSecondary,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(28.dp))

            if (state.mode != AccountMode.RESET) {
                OutlinedButton(
                    onClick = { viewModel.signInWithGoogle(context) },
                    enabled = !state.isLoading,
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, IptvColors.SurfaceHigh),
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                ) {
                    Text("G", color = IptvColors.TextPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.size(12.dp))
                    Text(tr(R.string.continue_with_google), color = IptvColors.TextPrimary, style = MaterialTheme.typography.labelLarge)
                }
                Spacer(Modifier.height(20.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    HorizontalDivider(Modifier.weight(1f), color = IptvColors.SurfaceHigh)
                    Text(tr(R.string.or), color = IptvColors.TextSecondary, modifier = Modifier.padding(horizontal = 12.dp))
                    HorizontalDivider(Modifier.weight(1f), color = IptvColors.SurfaceHigh)
                }
                Spacer(Modifier.height(20.dp))
            }

            LoginField(
                value = state.email,
                onValueChange = viewModel::onEmailChange,
                label = tr(R.string.email),
                keyboardType = KeyboardType.Email,
                imeAction = if (state.mode == AccountMode.RESET) ImeAction.Done else ImeAction.Next,
                leading = { Icon(Icons.Filled.Email, contentDescription = null) },
                onNext = { focusManager.moveFocus(FocusDirection.Down) },
                onDone = submit,
            )
            if (state.mode != AccountMode.RESET) {
                Spacer(Modifier.height(14.dp))
                LoginField(
                    value = state.password,
                    onValueChange = viewModel::onPasswordChange,
                    label = if (state.mode == AccountMode.SIGN_UP) tr(R.string.password_min) else tr(R.string.password),
                    leading = { Icon(Icons.Filled.Lock, contentDescription = null) },
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done,
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    trailing = {
                        TextButton(onClick = { showPassword = !showPassword }) {
                            Text(if (showPassword) tr(R.string.hide) else tr(R.string.show), color = IptvColors.TextSecondary)
                        }
                    },
                    onDone = submit,
                )
            }

            state.error?.let {
                Spacer(Modifier.height(16.dp))
                Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
            }
            state.info?.let {
                Spacer(Modifier.height(16.dp))
                Text(it, color = IptvColors.AccentBright, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
            }

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = submit,
                enabled = state.canSubmit,
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = IptvColors.Accent),
                modifier = Modifier.fillMaxWidth().height(54.dp),
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(color = IptvColors.TextPrimary, strokeWidth = 2.dp, modifier = Modifier.size(22.dp))
                } else {
                    Text(
                        when (state.mode) {
                            AccountMode.SIGN_IN -> tr(R.string.sign_in_caps)
                            AccountMode.SIGN_UP -> tr(R.string.create_account_caps)
                            AccountMode.RESET -> tr(R.string.send_link_caps)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            when (state.mode) {
                AccountMode.SIGN_IN -> {
                    TextButton(onClick = { viewModel.setMode(AccountMode.RESET) }) {
                        Text(tr(R.string.forgot_password), color = IptvColors.TextSecondary)
                    }
                    TextButton(onClick = { viewModel.setMode(AccountMode.SIGN_UP) }) {
                        Text(tr(R.string.no_account_yet), color = IptvColors.AccentBright)
                    }
                }
                AccountMode.SIGN_UP, AccountMode.RESET -> TextButton(onClick = { viewModel.setMode(AccountMode.SIGN_IN) }) {
                    Text(tr(R.string.already_account), color = IptvColors.AccentBright)
                }
            }
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = { uriHandler.openUri(Legal.PRIVACY_POLICY_URL) }) {
                Text(
                    tr(R.string.accept_privacy),
                    color = IptvColors.TextSecondary,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}
