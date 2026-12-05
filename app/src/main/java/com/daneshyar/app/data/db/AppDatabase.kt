package com.daneshyar.app.data.db
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Entity data class Course(@PrimaryKey(autoGenerate=true) val id:Long=0,val name:String,val professor:String="",val units:Int=0,val color:Int=0xff1e6fd9.toInt())
@Dao interface CourseDao { @Query("SELECT * FROM Course ORDER BY name") fun observe():Flow<List<Course>>; @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun save(course:Course); @Delete suspend fun delete(course:Course) }
@Database(entities=[Course::class],version=1,exportSchema=false) abstract class AppDatabase:RoomDatabase(){ abstract fun courses():CourseDao }
