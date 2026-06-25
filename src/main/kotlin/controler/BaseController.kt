package controler

import MainFlip7
import javafx.event.Event
import javafx.event.EventHandler
import javafx.stage.Stage

abstract class BaseController<E : Event>(protected var main : MainFlip7) : EventHandler<E>{

    protected val stage : Stage
        get() = main.primaryStage

}