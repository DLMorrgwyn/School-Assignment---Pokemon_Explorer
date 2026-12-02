package com.example.pokemonexplorer.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.Room.databaseBuilder
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.pokemonexplorer.data.local.entity.AbilityDescriptionEntity
import com.example.pokemonexplorer.data.local.dao.PokemonDAO
import com.example.pokemonexplorer.data.local.entity.PokemonEntity
import com.example.pokemonexplorer.data.local.entity.PokemonTypeEntity
import com.example.pokemonexplorer.data.local.entity.PokemonAbilityEntity
import com.example.pokemonexplorer.data.local.entity.PokemonImageEntity

@Database(
    entities = [
        PokemonEntity::class,
        PokemonTypeEntity::class,
        PokemonAbilityEntity::class,
        PokemonImageEntity::class,
        AbilityDescriptionEntity::class
               ],
    version = 2,
    exportSchema = true
)
abstract class PokemonDB : RoomDatabase() {

    abstract fun pokemonDAO(): PokemonDAO

    companion object{

        @Volatile
        private var INSTANCE: PokemonDB? = null
        private val MIGRATION_1_2 =object : Migration(1,2){
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                      CREATE TABLE IF NOT EXISTS ability_descriptions(
                        abilityName TEXT NOT NULL,
                        abilityDescription TEXT NOT NULL,
                        PRIMARY KEY(abilityName)
                        )
                    """.trimIndent()
                )
            }

        }

        fun getDatabase(context: Context): PokemonDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PokemonDB::class.java,
                    "pokemon_database"
                ).addMigrations(MIGRATION_1_2).build()
                INSTANCE = instance
                instance
            }
        }
    }
}