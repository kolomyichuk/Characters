package com.example.characters.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.characters.data.room.converters.CharacterConverter
import com.example.characters.data.room.dao.CharacterDao
import com.example.characters.data.room.entity.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1)
@TypeConverters(CharacterConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getCharactersDao(): CharacterDao
}
