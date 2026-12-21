package app.miaw
import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
class SecureStorage(context:Context) {
 private val prefs=context.getSharedPreferences("secure",Context.MODE_PRIVATE)
 private fun secretKey():SecretKey {
  val store=KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
  (store.getKey(ALIAS,null) as? SecretKey)?.let { return it }
  val spec=KeyGenParameterSpec.Builder(ALIAS,KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build()
  return KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES,"AndroidKeyStore").apply { init(spec) }.generateKey()
 }
 fun save(apiKey:String) { val c=Cipher.getInstance(MODE).apply { init(Cipher.ENCRYPT_MODE,secretKey()) }; val d=c.iv+c.doFinal(apiKey.toByteArray()); prefs.edit().putString("key",Base64.encodeToString(d,Base64.NO_WRAP)).apply() }
 fun read():String?=runCatching { val d=Base64.decode(prefs.getString("key",null)!!,Base64.NO_WRAP); val c=Cipher.getInstance(MODE).apply { init(Cipher.DECRYPT_MODE,secretKey(),GCMParameterSpec(128,d,0,12)) }; String(c.doFinal(d,12,d.size-12)) }.getOrNull()
 fun hasKey()=read()!=null
 fun delete()=prefs.edit().remove("key").apply()
 private companion object { const val ALIAS="miaw_api_key"; const val MODE="AES/GCM/NoPadding" }
}