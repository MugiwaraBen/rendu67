package model

import utility.Joueur
import iut.info1.flip7.IJoueur

class ModelGameSetting {

    private val playerList = mutableListOf<IJoueur>(Joueur("player 1"))
    private var endScore : Int = 200



    fun addNewPlayer(newPlayer : IJoueur): Boolean{

        if (playerList.size > 4){
            return false
        }

        playerList.add(newPlayer)
        return true
    }
    fun addNewPlayer(index : Int, newPlayer : IJoueur): Boolean{
        if (playerList.size > 4 || index !in 0..4){
            return false
        }

        playerList.add(index, newPlayer)
        return true
    }
    fun removePlayer(index : Int): Boolean{
        if (playerList.size > 4 || index !in 0..4){
            return false
        }

        playerList.removeAt(index)
        return true
    }
    fun changeNameWithIndex(index : Int, newName : String) : Boolean{
        if (index !in 0..3){
            return false
        }
        val player = playerList[index] as? Joueur
        player?.changerNom(newName)
        return player != null
    }
    fun getCountPlayer() : Int{

        var count : Int = 0

        for (player in playerList){
            if (player is Joueur){
                count += 1
            }
        }

        return count
    }
    fun getCountBot() : Int{

        var count : Int = 0

        //TODO

        return count
    }
    fun getPlayerList() : List<IJoueur>{
        return playerList.toList()
    }
    fun getPlayer(index : Int) : IJoueur{
        return playerList[index]
    }

    fun changeEndScore(number : Int) : Boolean{
        if (number < 1){
            return false
        }
        endScore = number
        return true
    }
    fun getEndScore() : Int{
        return endScore
    }

    fun plus1(){
        endScore += 1
    }
    fun minus1(){
        endScore -= 1
    }
    fun plus20(){
        endScore += 20
    }
    fun minus20(){
        endScore -= 20
    }
    fun plus100(){
        endScore += 100
    }
    fun minus100(){
        endScore -= 100
    }
}