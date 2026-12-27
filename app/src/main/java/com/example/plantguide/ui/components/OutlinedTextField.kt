package com.example.plantguide.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.LightGreen
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable
fun PlantGuideOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    isError: Boolean = false,
    singleLine: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    supportingText: (@Composable () -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        isError = isError,
        singleLine = singleLine,
        shape = RoundedCornerShape(12.dp),
        label = {
            Text(
                text = label,
                fontFamily = PoppinsFamily
            )
        },
        placeholder = placeholder?.let {
            {
                Text(
                    text = it,
                    fontFamily = PoppinsFamily
                )
            }
        },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        supportingText = supportingText,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        colors = plantGuideTextFieldColors(),
        modifier = modifier.fillMaxWidth()
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlantGuideSecureTextField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    label: String = "Şifre",
    placeholder: String? = null,
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: (@Composable () -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
) {
    var passwordHidden by remember { mutableStateOf(true) }
    val description = if (passwordHidden) "Şifreyi Göster" else "Şifreyi Gizle"

    OutlinedSecureTextField(
        state = state,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        isError = isError,
        shape = RoundedCornerShape(12.dp),
        label = { Text(label, fontFamily = PoppinsFamily) },
        placeholder = placeholder?.let {
            { Text(it, fontFamily = PoppinsFamily) }
        },
        supportingText = supportingText,
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_lock),
                contentDescription = null,
                tint = LeafGreen,
                modifier = Modifier.size(32.dp)
            )
        },
        trailingIcon = {
            TooltipBox(
                positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                    TooltipAnchorPosition.Above
                ),
                tooltip = { PlainTooltip { Text(description) } },
                state = rememberTooltipState(),
            ) {
                IconButton(onClick = { passwordHidden = !passwordHidden }) {
                    Icon(
                        painter = painterResource(
                            if (passwordHidden) R.drawable.ic_visibility
                            else R.drawable.ic_visibility_off
                        ),
                        contentDescription = description,
                        tint = DarkGreen
                    )
                }
            }
        },
        textObfuscationMode =
            if (passwordHidden) TextObfuscationMode.System
            else TextObfuscationMode.Visible,
        keyboardOptions = keyboardOptions.copy(
            autoCorrectEnabled = false,
            keyboardType =
                if (passwordHidden) KeyboardType.Password
                else KeyboardType.PasswordVisible,
        ),
        onKeyboardAction = onKeyboardAction,
        colors = plantGuideTextFieldColors()
    )
}
@Composable
private fun plantGuideTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = DarkGreen,
    unfocusedTextColor = DarkGreen,
    disabledTextColor = LeafGreen.copy(alpha = 0.6f),
    focusedBorderColor = DarkGreen,
    unfocusedBorderColor = LightGreen,
    focusedLabelColor = DarkGreen,
    unfocusedLabelColor = LeafGreen,
    cursorColor = DarkGreen,
    focusedContainerColor = CreamBg,
    unfocusedContainerColor = CreamBg,
    disabledContainerColor = CreamBg,
    errorContainerColor = CreamBg
)