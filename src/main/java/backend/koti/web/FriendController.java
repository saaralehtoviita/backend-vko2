package backend.koti.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import backend.koti.domain.Friend;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class FriendController {

    //luodaan uusi lista
    public static List<Friend> friendList = new ArrayList<>();

    //listan näyttäminen & lomakkeen tyhjentäminen
    @GetMapping("/friendlist")
    public String showFriends(Model model) {
        model.addAttribute("friends", friendList);
        model.addAttribute("friend", new Friend()); //tyhjä objekti lomakkeelle
        return "friendlist";
    }
    
    //objektin Friend lisääminen listaan
    @PostMapping("/friendlist")
    public String addFriend(Friend friend, Model model) {
        friendList.add(friend);
        return "redirect:/friendlist";
    }
}
