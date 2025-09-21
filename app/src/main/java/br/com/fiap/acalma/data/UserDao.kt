package br.com.fiap.mindtek.data

import androidx.room.*
import br.com.fiap.mindtek.data.User

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User)

    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>
}
