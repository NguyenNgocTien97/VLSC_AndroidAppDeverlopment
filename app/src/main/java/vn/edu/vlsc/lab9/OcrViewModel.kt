package vn.edu.vlsc.lab9

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel quản lý trạng thái OCR.
 * Tối ưu hóa: chỉ cập nhật text khi kết quả ổn định qua 3 khung liên tiếp.
 */
class OcrViewModel : ViewModel() {
    companion object {
        private const val TAG = "OcrViewModel"
        const val STABLE_FRAMES_REQUIRED = 3
    }

    private val repository = OcrRepository()

    private val _recognizedText = MutableStateFlow("")
    val recognizedText: StateFlow<String> = _recognizedText.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private val _errorEvents = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    val errorEvents: SharedFlow<Int> = _errorEvents.asSharedFlow()

    private var candidateText: String? = null
    private var candidateStreak = 0

    fun createAnalyzer(): OcrAnalyzer = OcrAnalyzer(
        repository = repository,
        shouldProcess = { !_isPaused.value },
        onText = ::onTextRecognized,
        onError = ::onRecognitionError
    )

    fun togglePause() {
        val nowPaused = !_isPaused.value
        _isPaused.value = nowPaused
        if (!nowPaused) {
            resetCandidate()
        }
    }

    private fun onTextRecognized(text: String) {
        if (_isPaused.value) return
        val normalized = text.trim()
        if (normalized.isEmpty()) return

        if (normalized == candidateText) {
            if (candidateStreak < STABLE_FRAMES_REQUIRED) candidateStreak++
        } else {
            candidateText = normalized
            candidateStreak = 1
        }

        if ((candidateStreak >= STABLE_FRAMES_REQUIRED || _recognizedText.value.isEmpty()) && normalized != _recognizedText.value) {
            _recognizedText.value = normalized
        }
    }

    private fun resetCandidate() {
        candidateText = null
        candidateStreak = 0
    }

    private fun onRecognitionError(error: Exception) {
        Log.e(TAG, "ML Kit nhận diện thất bại", error)
        _errorEvents.tryEmit(R.string.error_ocr)
    }

    override fun onCleared() {
        repository.close()
        super.onCleared()
    }
}