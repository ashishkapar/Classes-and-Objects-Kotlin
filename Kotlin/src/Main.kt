import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
open public class SmartDevice(val name:String,val  category: String) {
    var deviceStatus = "off"
    var deviceTurnOnCount = 0
    open fun deviceOn(){
        deviceStatus = "on"
        deviceTurnOnCount++
        println("The device $name is turned on")
    }

    fun printDeviceTurnOnCount(){
        println("The device turn on count is $deviceTurnOnCount")
    }

    open fun deviceOff(){
        deviceStatus = "off"
        println("The device $name is turned off")
    }

    fun devicePrint(){
        println("Name: $name, Category: $category, Device Status: $deviceStatus")
    }

}


class SmartTv(name: String, category:String = "Entertainment"): SmartDevice(name,category){

    var volume by RangeRegulator(20,0,100)


    var channel by RangeRegulator(1,1,200)

    fun increaseVolumeLevel(){
        volume++
    }
    fun decreaseVolumeLevel(){
        volume--
    }

    fun nextChannel(){
        channel++
    }
    fun previousChannel(){
        channel--
    }


    override fun deviceOn(){
        super.deviceOn()
    }
    override fun deviceOff(){
        super.deviceOff()
    }
}


class SmartLight(name:String, category:String="Utility"): SmartDevice(name,category){
    var brightnessLevel by RangeRegulator(50,0,100)

    override fun deviceOn(){
        super.deviceOn()
    }

    override fun deviceOff(){
        super.deviceOff()
    }

    fun increaseBrightness(){
        brightnessLevel++
    }
    fun decreaseBrightness(){
        brightnessLevel--
    }
}

class SmartHome(val smartTv:SmartTv,val  smartLight:SmartLight){

    fun turnOnTv(){
        smartTv.deviceOn()
    }

    fun turnOffTv(){
        smartTv.deviceOff()
    }

    fun turnOnLight(){
        smartLight.deviceOn()
    }
    fun turnOffLight(){
        smartLight.deviceOff()
    }
    fun increaseTvVolume(){
        smartTv.increaseVolumeLevel()
    }
    fun decreaseTvVolume(){
        smartTv.decreaseVolumeLevel()
    }
    fun nextTvChannel(){
        smartTv.nextChannel()
    }
    fun previousTvChannel(){
        smartTv.previousChannel()
    }
    fun printSmartTvInfo(){
        smartTv.devicePrint()
    }



    fun increaseLightBrightness(){
        smartLight.increaseBrightness()
    }
    fun decreaseLightBrightness(){
        smartLight.decreaseBrightness()
    }
    fun printSmartLightInfo(){
        smartLight.devicePrint()
    }


    fun turnOffAllDevices(){
        smartLight.deviceOff()
        smartTv.deviceOff()
    }
}

class RangeRegulator(initialValue:Int,
                     private val minValue:Int,
                     private val maxValue: Int
): ReadWriteProperty<Any?, Int>{

    var fieldData = initialValue
    override fun getValue(thisRef: Any?, property: KProperty<*>): Int {
        return fieldData
    }
    override fun setValue(thisRef:Any?, property: KProperty<*>,value: Int){
        if (value in minValue..maxValue){
            fieldData = value
        }
    }
}


fun main(){
    val tv1 = SmartTv("Samsung A1")

    val light1 = SmartLight("Google Light 1")

    val smartHome = SmartHome(tv1,light1)
    // test
    smartHome.turnOnLight()
    light1.printDeviceTurnOnCount()
    smartHome.turnOnLight()
    light1.printDeviceTurnOnCount()


}