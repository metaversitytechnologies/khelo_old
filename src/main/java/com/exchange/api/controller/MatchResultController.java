package com.exchange.api.controller;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.EXMatchAbndAndTie;
import com.exchange.api.bean.Event;
import com.exchange.api.bean.EventProjection;
import com.exchange.api.bean.ExFancyResult;
import com.exchange.api.bean.Market;
import com.exchange.api.bean.MarketResult;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.bean.SelectionIds;
import com.exchange.api.repositiry.EXMatchAbndAndTieRepository;
import com.exchange.api.repositiry.EventRepository;
import com.exchange.api.repositiry.ExFancyResultRepository;
import com.exchange.api.repositiry.FancyRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.api.repositiry.MarketResultRepository;
import com.exchange.api.repositiry.SelectionIdRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


@RestController
@RequestMapping("/api/results")
public class MatchResultController {

	@Autowired
    MarketResultRepository marketResultRepository;
	
	@Autowired
	ExFancyResultRepository fancyResultRepository;
	
	@Autowired
	FancyRepository fancyRepository;
	
	@Autowired
	EXMatchAbndAndTieRepository  matchAbndAndTieRepository;
	
	@Autowired
	EventRepository eventRepository;
	
	@Autowired
	MarketRepository eventMarketRepository;
	
	@Autowired
	private ObjectMapper objectMapper; // Jackson mapper (Spring Boot already provides)
	
	@Autowired
	SelectionIdRepository selectionIdRepository;


  

    @GetMapping("/last50Result")
    public ResponseEntity<Map<String, Object>> getLast50Results() {
    	  
    	List<MarketResult> matchResults = marketResultRepository.findLast50Results();
           List<ExFancyResult> fancyResults = fancyResultRepository.findLast100CompletedResults();

           // Combine results in a response map
           Map<String, Object> resMap = new LinkedHashMap<>();
           resMap.put("matchResult", matchResults);
           resMap.put("fancyResult", fancyResults);

           // Final JSON structure
           Map<String, Object> response = new LinkedHashMap<>();
           response.put("status", true);
           response.put("res", resMap);

           return ResponseEntity.ok(response);
    }
    
    @GetMapping("/suspended-fancy")
    public ResponseEntity<Map<String, Object>> getSuspendedFancyResults(
            @RequestParam(defaultValue = "50") int count) {

        List<MatchFancy> fancyResults = fancyRepository.findSuspendedFancyResults(count);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("data", fancyResults);

        return ResponseEntity.ok(response);
    }

    
    @GetMapping("/abandoned-tie-markerts")
    public ResponseEntity<Map<String, Object>> getAbondedResultCricket(
            @RequestParam(defaultValue = "50") int count) {

        List<EXMatchAbndAndTie> fancyResults = matchAbndAndTieRepository.findLast100AbondedResultCricket();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("data", fancyResults);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/event")
    public ResponseEntity<Map<String, Object>> EventList() {

    	List<EventProjection> events =  eventRepository.findLast50ActiveEvent();

        Map<String, Object> innerMap = new LinkedHashMap<>();
        innerMap.put("4", events);

        // outer response map
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("res", innerMap);

        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/activeEvent")
    public ResponseEntity<Map<String, Object>> findLast50ActiveEvent() {

        List<Event> events = eventRepository.findTop20ByIsactiveTrueAndStatusTrueOrderByCreatedonAsc();
        Map<String, Object> innerMap = new LinkedHashMap<>();
        innerMap.put("4", events);
       
        // outer response map
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("res", innerMap);

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/market/{eventId}")
    public ResponseEntity<Map<String, Object>> findByEventIdANdIsactiveTrue(@PathVariable int eventId) {

        List<Market> marketList  = eventMarketRepository.findByEventIdAndIsactiveTrue(eventId);
        List<Map<String, Object>> enrichedMarkets = new ArrayList<>();
        
        
        for (Market market : marketList) {
            // Convert entity → map automatically
            Map<String, Object> marketMap = objectMapper.convertValue(market, new TypeReference<>() {});

            // Fetch selections for that market
            List<SelectionIds> selections = selectionIdRepository.findByMarketid(market.getMarketid());

            // Convert selection list to a simple structure (optional)
            List<Map<String, Object>> selectionList = selections.stream().map(sel -> {
                Map<String, Object> sMap = new LinkedHashMap<>();
                sMap.put("id", sel.getId());
                sMap.put("runner_name", sel.getRunnerName());
                sMap.put("selectionid", sel.getSelectionid());
                return sMap;
            }).collect(Collectors.toList()); // ✅ compatible with Java 8/11

            // Add to market
            marketMap.put("selections", selectionList);

            enrichedMarkets.add(marketMap);
        }



       
        Map<String, Object> innerMap = new LinkedHashMap<>();
        innerMap.put(String.valueOf(eventId), enrichedMarkets);

        // 4️⃣ Final response
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("res", innerMap);
        return ResponseEntity.ok(response);
    }
    
    
    
    @GetMapping("/allactive-fancy/{count}")
     public ResponseEntity<Map<String, Object>> findByallActiveFancy(@PathVariable int count) {

        List<MatchFancy> fancy = fancyRepository.findByallActiveFancy(count);

       
        // outer response map
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("data", fancy);

        return ResponseEntity.ok(response);
    }
    
    
    
    
    @GetMapping("/match-fancy/{eventId}/{filtered}")
    public ResponseEntity<Map<String, Object>> findByEventId(
            @PathVariable int eventId,
            @PathVariable int filtered) {

        // 1️⃣ Get all active fancy by eventId
        List<MatchFancy> fancyList = fancyRepository.findByallActiveFancyIsShow(eventId,true);

        // 2️⃣ Apply filter only when filtered == 1
        if (filtered == 1) {

            // ❌ keywords to exclude (ALL lowercase)
            List<String> excludedKeywords = Arrays.asList(
            		"run bhav",
                    "total match runs",
                    "total match run",
                    "total match",
                     "wkt lost",
                     "total players facing",
                    "highest scoring",
                    "most balls",
                    "most wickets",
                    "1st inn highest",
                    "boundaries bhav",
                    "two boundaries bhav",
                    "scoring over",
                    "match wicket",
                    "match six",
                    "match four",
                    "no boundaries",
                    "plus balls",
                    "digit scorers"
            );

            // ❌ decimal pattern (3.3, 1.5, 10.25 etc — anywhere in string)
            Pattern decimalPattern = Pattern.compile("\\d+\\.\\d+");

            fancyList = fancyList.stream()
                    .filter(fancy -> {

                        if (fancy.getName() == null) {
                            return false;
                        }

                        String name = fancy.getName()
                                .toLowerCase()
                                .replaceAll("\\s+", " ")
                                .trim();

                        // ❌ keyword match
                        boolean hasExcludedKeyword = excludedKeywords.stream()
                                .anyMatch(name::contains);

                        // ❌ decimal found
                        boolean hasDecimal = decimalPattern.matcher(name).find();

                        boolean keep = !hasExcludedKeyword && !hasDecimal;

                        if (!keep) {
                            System.out.println("❌ Excluded Fancy: " + name);
                        }

                        return keep;
                    })
                    .collect(Collectors.toList());
        }

        // 3️⃣ Response structure
        Map<String, Object> innerMap = new LinkedHashMap<>();
        innerMap.put(String.valueOf(eventId), fancyList);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("res", innerMap);

        return ResponseEntity.ok(response);
    }

    
    @GetMapping("/match-fancy-is-show/{eventId}/{filtered}")
    public ResponseEntity<Map<String, Object>> MatchFancyIsShow(
            @PathVariable int eventId,
            @PathVariable int filtered) {

    	Boolean isShow =false;
    	if(filtered == 1) {
    		isShow=true;
    	}
        // 1️⃣ Get all active fancy by eventId
        List<MatchFancy> fancyList = fancyRepository.findByallActiveFancyIsShow(eventId,isShow);

        // 3️⃣ Response structure
        Map<String, Object> innerMap = new LinkedHashMap<>();
        innerMap.put(String.valueOf(eventId), fancyList);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", true);
        response.put("res", innerMap);

        return ResponseEntity.ok(response);
    }

    
}
