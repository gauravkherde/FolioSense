package com.portfoliocompass.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.portfoliocompass.databinding.ActivityAuthBinding
import com.portfoliocompass.viewmodel.AuthState
import com.portfoliocompass.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private val viewModel: AuthViewModel by viewModels()

    private enum class AuthMode { SIGN_IN, SIGN_UP, RESET }
    private var mode = AuthMode.SIGN_IN

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupClickListeners()
        updateUI()
    }

    private fun setupObservers() {
        viewModel.authState.observe(this) { state ->
            when (state) {
                is AuthState.SignedIn, is AuthState.SignedUp -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
                is AuthState.PasswordResetSent -> {
                    showToast("Password reset email sent! Check your inbox.")
                    mode = AuthMode.SIGN_IN
                    updateUI()
                    viewModel.clearState()
                }
                is AuthState.Error -> {
                    showToast(state.message)
                    viewModel.clearState()
                }
                else -> {}
            }
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.btnPrimary.isEnabled = !loading
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
    }

    private fun setupClickListeners() {
        binding.btnPrimary.setOnClickListener {
            val email    = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (email.isBlank()) { binding.etEmail.error = "Email required"; return@setOnClickListener }

            when (mode) {
                AuthMode.SIGN_IN -> {
                    if (password.isBlank()) { binding.etPassword.error = "Password required"; return@setOnClickListener }
                    viewModel.signIn(email, password)
                }
                AuthMode.SIGN_UP -> {
                    if (password.length < 6) { binding.etPassword.error = "Min 6 characters"; return@setOnClickListener }
                    viewModel.signUp(email, password)
                }
                AuthMode.RESET -> viewModel.resetPassword(email)
            }
        }

        binding.btnToggleMode.setOnClickListener {
            mode = if (mode == AuthMode.SIGN_IN) AuthMode.SIGN_UP else AuthMode.SIGN_IN
            updateUI()
        }

        binding.tvForgotPassword.setOnClickListener {
            mode = AuthMode.RESET
            updateUI()
        }

        binding.tvBackToSignIn.setOnClickListener {
            mode = AuthMode.SIGN_IN
            updateUI()
        }
    }

    private fun updateUI() {
        when (mode) {
            AuthMode.SIGN_IN -> {
                binding.tvTitle.text = "Welcome Back"
                binding.tvSubtitle.text = "Sign in to your portfolio"
                binding.btnPrimary.text = "Sign In"
                binding.btnToggleMode.text = "Don't have an account? Sign Up"
                binding.tilPassword.visibility = View.VISIBLE
                binding.tvForgotPassword.visibility = View.VISIBLE
                binding.tvBackToSignIn.visibility = View.GONE
            }
            AuthMode.SIGN_UP -> {
                binding.tvTitle.text = "Create Account"
                binding.tvSubtitle.text = "Start tracking your portfolio"
                binding.btnPrimary.text = "Sign Up"
                binding.btnToggleMode.text = "Already have an account? Sign In"
                binding.tilPassword.visibility = View.VISIBLE
                binding.tvForgotPassword.visibility = View.GONE
                binding.tvBackToSignIn.visibility = View.GONE
            }
            AuthMode.RESET -> {
                binding.tvTitle.text = "Reset Password"
                binding.tvSubtitle.text = "Enter your email to receive a reset link"
                binding.btnPrimary.text = "Send Reset Email"
                binding.btnToggleMode.visibility = View.GONE
                binding.tilPassword.visibility = View.GONE
                binding.tvForgotPassword.visibility = View.GONE
                binding.tvBackToSignIn.visibility = View.VISIBLE
            }
        }
        if (mode != AuthMode.RESET) binding.btnToggleMode.visibility = View.VISIBLE
    }

    private fun showToast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
}
