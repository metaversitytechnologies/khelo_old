<!-- top header -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>

<script id="sidebarhandler" type="text/x-handlebars-template">
{{#each data}}
	 <ul class="listitem2" id="accordion">
          <li class="link-one selectelist">
            <a href="#" id="main-link">{{sportName}}<i class="fa fa-plus-square-o"></i>
              <i class="fa fa-minus-square-o  text-dark" style="display: none;"></i></a>
               <ul class="sub-listitem2" id="accordion2">
           {{#each this.series}}     
			<li class="sub-selectelist"><a href="#" id="sub-link">{{seriesName}}
                   <i class="fa fa-plus-square-o "></i>
                   <i class="fa fa-minus-square-o  text-dark" style="display: none;"></i>
                   </a>
                    <ul class="date-listitem2">
                   {{#each this.date}} 
                      <li class="matchname-selectelist"><a href="#">{{startDate}}<i class="fa fa-plus-square-o"></i></a>
                        <ul class="team-name">
						{{#each this.match}} 
                          <li class="last-selectelist"><a href="#">{{matchName}} <i class="fa fa-plus-square-o"></i></a>
                         <ul class="team-odds">
                         {{#each this.market}}
							 <li class="last-selectelist"><a href="<s:url value="/innerExpo"/>/{{sportId}}/{{eventId}}/{{marketId}}">{{marketName}}</i></a></li>
						{{/each}} 
					     </ul>
                      </li>
					{{/each}} 
                        </ul>
                      </li>
					{{/each}}
                    </ul>
                </li>
            {{/each}}	
               </ul>  
          </li>
	</ul>  

{{/each}}  
</script>
<style>
.dotcssclass {
    height: 12px;
    width: 12px;
    background-color: #FFA500;
    border-radius: 50%;
    }
    
    #domainnameinner {
        color: #fff;
	    font-size: 14px;
	    width: 100%;
	    margin: 0 auto;
	    text-align: center;
	    font-weight: bold;
	    letter-spacing: 3px;
	    text-shadow: 3px 3px 5px rgba(0, 0, 0, 0.2);
	    font-size-adjust: 0.65;
    }
</style>

<div class="header">
     <div style= "display: flex;">
     <div style="width: 100px;">
     <div id="domainnameinner" onclick="window.location.href='/netExposure';"></div>
        <div style= "display: flex; justify-content: center; align-items: center; gap: 6px;">
        <!--<img src="/images/cricketball_img.png" class="imgclasslogo"/>
        <img src="/images/tennisball_img.png" class="imgclasslogo"/>
        <img src="/images/soccer_img.png" class="imgclasslogo"/>
        <img src="/images/tennisball_img.png" class="imgclasslogo"/>
        <img src="/images/cricketball_img.png" class="imgclasslogo"/>-->
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        </div>
        </div>
        <marquee behavior="" direction="" id="message_marquee" class="text-white" ></marquee>
     </div>
	 <div class="nav-row">
		<div class="nav-left">
		
		 <div class="logo">
		   <h4 style="color:white;" id="logo"></h4> 
		 </div>
		
		 <div class="navbar">
			
			 <div class="navbar-link responsive-menu">				
					<div class="cross-menu" >
						<i class="fa fa-times" ></i>
					</div>
				 <ul>
				 <s:if test="${user.usertype ne 6  }">
					  <li><a href="<s:url value="/userList"/>">List Of Clients</a></li>
					  </s:if>
					  
					  
					  
					   
						<s:if test="${user.usertype==6 }">
					  <li><a href="<s:url value="/sport"/>">Add Sport</a></li>
					  <li><a id="activeMatch" href="<s:url value="/activeMatch"/>">Active MatchList</a></li>
					  </s:if>
					  
					  
					  
						 <li><a href=" <s:url value="/netExposure"/>">Market Analysis</a></li>
					 
					<%-- 	 <li class="drop-link-one"><a href="#">Live Market<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-one" >
						   <ul id="livemarket">
						 </ul>
					   </div>
					</li> --%>
					
					<li><a href=" <s:url value="/LiveCasino"/>">LiveCasino</a></li>
					
					<li><a href=" <s:url value="/VCasino"/>">Virtual Casino</a></li>
					
					<li><a href=" <s:url value="/auraCasinoListPage"/>">Aura</a></li>
					 
					 
					<%--  <li><a href=" <s:url value="/innerExpo/2378961/2102101733/1.2102101733333"/>">Election</a></li> --%>
					 
					 <s:if test="${user.usertype==4}">
					 <li class="drop-link-one"><a href="#">Settings<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-one" >
						   <ul>
							  
							  
							 
								<li><a href="<s:url value="/message"/>">Set Message</a></li>
							   <li><a href="<s:url value="/deletedBets"/>">Deleted Bet</a></li>
							   <li><a href="<s:url value="/deleteBets"/>">Delete Bet</a></li>
							   <li><a href="<s:url value="/minMaxBetSetAmount"/>">Min Max Bet Amont</a></li>
								<li><a href="<s:url value="/powerUser"/>">Power User</a></li>
								<li><a href="<s:url value="/powerUserList"/>">Power User List</a></li>
								<li><a href="<s:url value="/addManualMatch"/>">addManualMatch</a></li>
								<li><a href="<s:url value="changePartnership"/>">change Partnership</a></li>
								<li><a href="<s:url value="matchMessage"/>">match Message</a></li>
								<li><a href="<s:url value="userBetCount"/>">userBetCheck</a></li>
								<li><a href="<s:url value="/auraMultiplier"/>">Aura Multiplier</a></li>
								<li><a href="<s:url value="/api/admin/suspectUserList"/>">Funting User</a></li>
								<li><a href="<s:url value="/api/admin/loginBannerPage"/>">Login Banner</a></li>
						  </ul>
					   </div>
					</li>
					 </s:if>
					 
					 
					 
					   <s:if test="${user.usertype==6}">
					 <li class="drop-link-one"><a href="#">Settings<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-one" >
						   <ul>
							  
								<li><a href="<s:url value="/addManualMatch"/>">addManualMatch</a></li>
						  </ul>
					   </div>
					</li>
					 </s:if>
					 
					 <s:if test="${user.usertype ne 6 }">
					  <li class="drop-link-two"><a href="#">Report<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-two" >
						   <ul>
							   <li><a href="<s:url value="/statements"/>">Account Statement</a></li>
							   <li><a href="<s:url value="/settlementlist"/>">Settlement List</a></li>
							   <li><a href="<s:url value="/currentBets"/>">Current Bet</a></li>
								
								  <li><a href="<s:url value="/sportDetail"/>">Profit & Loss</a></li>
								  <li><a href="<s:url value="/casinoPnL"/>">Casino Profit & Loss</a></li>
								  <li><a href="<s:url value="/auraPnL"/>">Aura Profit & Loss</a></li>
								  <li><a href="<s:url value="/casinoProfitLoss"/>">Casino Detail</a></li>
								  <%-- <li><a href="<s:url value="/casinoresult"/>">Casino Result Report</a></li> --%>
								  <li><a href="<s:url value="/betHistory"/>">Bet History</a></li>
								 <li><a href="<s:url value="/lenadena"/>">Lena Dena</a></li>
								   <li><a href="<s:url value="/closedaccount"/>">Closed Account</a></li>
						   </ul>
					   </div>	
				   </li>
				   </s:if>
				   
				 
			  
				<s:if test="${user.usertype==6}">
					<li class="drop-link-two"><a href="#">Result<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-two" >
						   <ul>
							   <li><a href="<s:url value="/openMarket"/>">Match Result</a></li>
								 <li><a href="<s:url value="/openFancy"/>">Fancy Result</a></li>
								 <li><a href="<s:url value="/finishedMatchFancy"/>">Fancy Result New</a></li>
							   
						   </ul>
					   </div>
				   </li>
				   </s:if>
				   
				   <s:if test="${user.usertype==4}">
					<li class="drop-link-two"><a href="#">Result<i class="fa fa-caret-down text-white" ></i></a>
					   <div class="dropdown-content-two" >
						   <ul>
							   <li><a href="<s:url value="/openMarket"/>">Match Result</a></li>
								 <li><a href="<s:url value="/openFancy"/>">Fancy Result</a></li>
								 
						   </ul>
					   </div>
				   </li>
				   </s:if>
			  
				 </ul>
				  
			 </div>
	 </div>		
	<!--Mobile Items-->
	<div class="navbar navbar-link mobile-items">
		<ul>
			<s:if test="${user.usertype ne 6  }">
			  <li><a href="<s:url value="/userList"/>">Clients</a></li>
			</s:if>
			<li><a href=" <s:url value="/netExposure"/>">Markets</a></li>
		</ul>
	</div>

	 </div>
	 <div class="nav-right">
		<div class="right-link">
		<div class="toggle-btn btn-rightmenu ml-2 mt-0 pull-right">
		   <span class="t-one "></span>
		   <span class="t-two "></span>
		   <span class="t-three "></span>
		 </div>
		 <div class="toggle-play">
		   <li class="toggle-link"> <a href="#"> ${user.userid}<i class="fa fa-caret-down text-white" ></i></a>
			 <div class="toggle-content">
			   <a href="<s:url value="/api/secureauth"/>"  >Secure Auth Verification</a>
			   <a href="<s:url value="changePassword"/>"  >Change Password</a>
				 <s:if test="${user.usertype==4}">
			   <a href="javascript:void(0)" onclick="chipDepositeModal('${user.id}','${user.userid}')">Deposite Chip</a>
			   </s:if>
			   <a href="avascript:void(0)" onclick="selfLogoutAdmin('${user.id}')">Logout</a>
		   </div>
		   </li>
		  
		 </div>
		 
		 
		 
		 
		 <!--<div class="clint-box">
			 <input type="text" placeholder="All Clients">
			 <i class="fa fa-search-plus" onclick=" alertFunction()"></i>
		 </div>-->
		 </div>
	 </div> 
</div>
 <input type="hidden" id="parentId">
<input type="hidden" id="childId">
<input type="hidden" id="userName">
<input type="hidden" id="userType">
<!--  <marquee behavior="" direction="" id="message_marquee" class="text-white" ></marquee> -->
 </div>

<!-- end header  --> 

<!-- side menubar -->
<div class="side-menubar" id="side-menubar">
      <h2>Sports</h2>
      <div class="cross-btn" >
        <i class="fa fa-times" ></i>
      </div>
      <div class="side-navbar" id="sidebarmenu">
      
      </div>
      <jsp:include page="chanepasswordmodal.jsp" />
      <jsp:include page="selfChipDepositeModal.jsp" />
    </div>
    <!-- end sidemenubar -->
    
       <script>

      var  userType='${user.usertype}';
	  var isRefreshingToken = false;
	  var backgroundRefreshTimer = null;
	  var tokenBootstrapPromise = null;
	  var originalJqueryAjax = null;

			function getCookieValue(name) {
				var cookieString = '; ' + document.cookie;
				var parts = cookieString.split('; ' + name + '=');
				if (parts.length === 2) {
					return parts.pop().split(';').shift();
				}
				return '';
			}

			/* Normalize any URL so that paths like "api/foo" become "/api/foo".
			   External URLs (http/https with a different origin) are returned unchanged. */
			function normalizeApiUrl(url) {
				if (!url || typeof url !== 'string') return url;
				try {
					var resolved = new URL(url, window.location.href);
					if (resolved.origin === window.location.origin) {
						return resolved.pathname + resolved.search + resolved.hash;
					}
				} catch (e) { /* fall through */ }
				return url;
			}

			function isExternalAbsoluteUrl(url) {
				return !!url && /^https?:\/\//i.test(url);
			}

			function isInternalApiUrl(url) {
				var normalizedUrl = normalizeApiUrl(url);
				return !isExternalAbsoluteUrl(normalizedUrl) && !!(normalizedUrl && normalizedUrl.indexOf('/api/') !== -1);
			}

			function resolveTransportMethod(method, isApiRoute) {
				var normalizedMethod = (method || 'GET').toUpperCase();
				if (isApiRoute && normalizedMethod === 'GET') {
					return 'POST';
				}
				return normalizedMethod;
			}

			function appendDataToUrl(url, data) {
				if (data == null || data === '') {
					return url;
				}
				var queryString = typeof data === 'string' ? data : $.param(data, true);
				if (!queryString) {
					return url;
				}
				return url + (url.indexOf('?') === -1 ? '?' : '&') + queryString;
			}

			function parseQueryString(queryString) {
				var queryObj = {};
				if (!queryString) {
					return queryObj;
				}
				var clean = queryString.charAt(0) === '?' ? queryString.substring(1) : queryString;
				if (!clean) {
					return queryObj;
				}
				clean.split('&').forEach(function(part) {
					if (!part) return;
					var idx = part.indexOf('=');
					var key = idx >= 0 ? part.substring(0, idx) : part;
					var val = idx >= 0 ? part.substring(idx + 1) : '';
					if (!key) return;
					queryObj[decodeURIComponent(key)] = decodeURIComponent(val.replace(/\+/g, ' '));
				});
				return queryObj;
			}

			function splitUrlAndQuery(url) {
				if (!url) {
					return { baseUrl: url, queryObj: {} };
				}
				var idx = url.indexOf('?');
				if (idx === -1) {
					return { baseUrl: url, queryObj: {} };
				}
				return {
					baseUrl: url.substring(0, idx),
					queryObj: parseQueryString(url.substring(idx + 1))
				};
			}

			function toQueryObject(data) {
				if (data == null) {
					return {};
				}
				if (typeof data === 'string') {
					return parseQueryString(data);
				}
				if ($.isPlainObject(data)) {
					return data;
				}
				return {};
			}

			function stripInternalSecurityHeaders(headers) {
				if (!headers) {
					return {};
				}
				delete headers['Authorization'];
				delete headers['authorization'];
				delete headers['X-Auth-Token'];
				delete headers['x-auth-token'];
				delete headers['X-CSRF-Token'];
				delete headers['x-csrf-token'];
				delete headers['X-Encrypted-Request'];
				delete headers['x-encrypted-request'];
				delete headers['X-Encrypted-Response'];
				delete headers['x-encrypted-response'];
				delete headers['X-Encrypted-Login'];
				delete headers['x-encrypted-login'];
				return headers;
			}

			function createRandomToken() {
				if (window.crypto && window.crypto.getRandomValues) {
					var bytes = new Uint8Array(16);
					window.crypto.getRandomValues(bytes);
					var parts = [];
					for (var i = 0; i < bytes.length; i++) {
						parts.push(('0' + bytes[i].toString(16)).slice(-2));
					}
					return parts.join('');
				}
				return String(new Date().getTime()) + String(Math.random()).replace('.', '');
			}

			function ensureCsrfToken() {
				var csrfToken = getCookieValue('csrfToken');
				if (csrfToken) {
					return csrfToken;
				}

				csrfToken = createRandomToken();
				var cookieValue = 'csrfToken=' + csrfToken + '; path=/; SameSite=Lax';
				if (window.location.protocol === 'https:') {
					cookieValue += '; Secure';
				}
				document.cookie = cookieValue;
				return csrfToken;
			}

			function supportsTransportEncryption() {
				return !!(window.crypto && window.crypto.subtle && window.TextEncoder && window.TextDecoder);
			}

			function getStoredJwtToken() {
				try {
					return localStorage.getItem('jwtToken') || '';
				} catch (e) {
					return '';
				}
			}

			async function ensureStoredJwtToken() {
				var existingToken = getStoredJwtToken();
				if (existingToken) {
					return existingToken;
				}

				if (!tokenBootstrapPromise) {
					var csrfToken = ensureCsrfToken();
					tokenBootstrapPromise = fetch('<s:url value="/api/auth/refresh"/>', {
						method: 'POST',
						headers: {
							'Accept': 'application/json',
							'X-CSRF-Token': csrfToken
						},
						credentials: 'same-origin'
					}).then(async function(response) {
						var responseData = null;
						try {
							responseData = await response.json();
						} catch (e) {
							responseData = null;
						}
						if (!response.ok) {
							return '';
						}
						var refreshedToken = response.headers.get('X-Auth-Token') || (responseData && responseData.token) || '';
						if (refreshedToken) {
							try { localStorage.setItem('jwtToken', refreshedToken); } catch (e) {}
						}
						return refreshedToken;
					}).catch(function() {
						return '';
					}).finally(function() {
						tokenBootstrapPromise = null;
					});
				}

				return tokenBootstrapPromise;
			}

			function bytesToBase64(bytes) {
				var binary = '';
				var chunkSize = 0x8000;
				for (var i = 0; i < bytes.length; i += chunkSize) {
					var chunk = bytes.subarray(i, Math.min(i + chunkSize, bytes.length));
					binary += String.fromCharCode.apply(null, chunk);
				}
				return window.btoa(binary);
			}

			function base64ToBytes(base64) {
				var binary = window.atob(base64);
				var bytes = new Uint8Array(binary.length);
				for (var i = 0; i < binary.length; i++) {
					bytes[i] = binary.charCodeAt(i);
				}
				return bytes;
			}

			async function importTransportKey(token) {
				var digest = await window.crypto.subtle.digest('SHA-256', new TextEncoder().encode(token));
				var keyBytes = new Uint8Array(digest).slice(0, 16);
				return window.crypto.subtle.importKey('raw', keyBytes, { name: 'AES-GCM' }, false, ['encrypt', 'decrypt']);
			}

			async function encryptPayloadWithToken(token, payload) {
				if (!supportsTransportEncryption() || !token) {
					return null;
				}
				var plaintext = typeof payload === 'string' ? payload : JSON.stringify(payload);
				var iv = new Uint8Array(12);
				window.crypto.getRandomValues(iv);
				var key = await importTransportKey(token);
				var cipherBuffer = await window.crypto.subtle.encrypt({ name: 'AES-GCM', iv: iv }, key, new TextEncoder().encode(plaintext));
				return bytesToBase64(iv) + '.' + bytesToBase64(new Uint8Array(cipherBuffer));
			}

			async function decryptPayloadWithToken(token, encryptedPayload) {
				var parts = encryptedPayload.split('.');
				if (parts.length !== 2) {
					throw new Error('Invalid encrypted payload format');
				}
				var iv = base64ToBytes(parts[0]);
				var cipherBytes = base64ToBytes(parts[1]);
				var key = await importTransportKey(token);
				var plainBuffer = await window.crypto.subtle.decrypt({ name: 'AES-GCM', iv: iv }, key, cipherBytes);
				return JSON.parse(new TextDecoder().decode(plainBuffer));
			}

			async function secureApiRequest(options) {
			     
				if (options.url) { options = $.extend({}, options, { url: normalizeApiUrl(options.url) }); }
				var isApiRoute = isInternalApiUrl(options.url);
				var method = (options.method || 'GET').toUpperCase();
				var transportMethod = resolveTransportMethod(method, isApiRoute);
				var shouldEncryptRequest = options.encryptRequest === true || (options.encryptRequest !== false && isApiRoute);
				var shouldEncryptResponse = options.encryptResponse === true || (options.encryptResponse !== false && isApiRoute);
				var token = await ensureStoredJwtToken();
				var headers = options.headers ? $.extend({}, options.headers) : {};
				if (!isApiRoute) {
					headers = stripInternalSecurityHeaders(headers);
				}
				var csrfToken = ensureCsrfToken();
				var requestPayload = options.data;
				var body;

				if (isApiRoute && token) {
					headers['Authorization'] = 'Bearer ' + token;
					headers['X-Auth-Token'] = token;
				}
				if (isApiRoute && method === 'GET') {
					headers['X-Internal-Method-Override'] = 'GET';
				}
				if (isApiRoute && csrfToken) {
					headers['X-CSRF-Token'] = csrfToken;
				}
				headers['Accept'] = 'application/json';

				if (isApiRoute) {
					var split = splitUrlAndQuery(options.url);
					var urlQuery = split.queryObj || {};
					options = $.extend({}, options, {
						url: split.baseUrl
					});

					if (method === 'GET') {
						var mergedQuery = $.extend({}, urlQuery, toQueryObject(requestPayload));
						requestPayload = { __transportQuery: mergedQuery };
						options = $.extend({}, options, { data: null });
					} else if (!$.isEmptyObject(urlQuery)) {
						var payloadObject = $.isPlainObject(requestPayload)
							? $.extend({}, requestPayload)
							: toQueryObject(requestPayload);
						payloadObject.__transportQuery = $.extend({}, urlQuery, payloadObject.__transportQuery || {});
						requestPayload = payloadObject;
						options = $.extend({}, options, { data: requestPayload });
					}
				}

				if (options.data != null) {
					headers['Content-Type'] = 'application/json; charset=utf-8';
					if (shouldEncryptRequest && supportsTransportEncryption() && token) {
						headers['X-Encrypted-Request'] = '1';
						body = JSON.stringify({ payload: await encryptPayloadWithToken(token, options.data) });
					} else {
						body = typeof options.data === 'string' ? options.data : JSON.stringify(options.data);
					}
				}

				// For internal GET routes transported as POST, always send a payload body too.
				if (isApiRoute && method === 'GET' && transportMethod === 'POST' && body == null) {
					headers['Content-Type'] = 'application/json; charset=utf-8';
					var payloadSource = requestPayload != null ? requestPayload : {};
					if (shouldEncryptRequest && supportsTransportEncryption() && token) {
						headers['X-Encrypted-Request'] = '1';
						body = JSON.stringify({ payload: await encryptPayloadWithToken(token, payloadSource) });
					} else {
						body = typeof payloadSource === 'string' ? payloadSource : JSON.stringify(payloadSource);
					}
				}

				if (shouldEncryptResponse && supportsTransportEncryption() && token) {
					headers['X-Encrypted-Response'] = '1';
				}

				var response = await fetch(options.url, {
					method: transportMethod,
					headers: headers,
					body: body,
					credentials: 'same-origin'
				});

				if (response.status === 401 && isApiRoute && !options._retry
						&& options.url.indexOf('/api/loginadmin') === -1
						&& options.url.indexOf('/api/auth/refresh') === -1) {
					if (refreshAccessTokenSync()) {
						return secureApiRequest($.extend({}, options, { _retry: true }));
					}
					try {
						localStorage.removeItem('jwtToken');
					} catch (e) {}
					window.location.replace('<s:url value="/adminlogin"/>');
					return {
						status: response.status,
						data: null,
						headers: response.headers
					};
				}

				var responseText = await response.text();
				var responseData = null;
				if (responseText) {
					try {
						responseData = JSON.parse(responseText);
					} catch (e) {
						responseData = responseText;
					}
				}
				if (shouldEncryptResponse && supportsTransportEncryption() && token && responseData && responseData.encrypted === true && responseData.payload) {
					responseData = await decryptPayloadWithToken(token, responseData.payload);
				}
				return {
					status: response.status,
					data: responseData,
					headers: response.headers
				};
			}

			function canUseSecureAjaxBridge(options) {
				if (!options || !options.url) { return false; }
				options.url = normalizeApiUrl(options.url);
				if (!isInternalApiUrl(options.url)) {
					return false;
				}
				if (options.async === false || options.dataType === 'jsonp' || options.dataType === 'script') {
					return false;
				}
				if (options.contentType === false || options.processData === false) {
					return false;
				}
				if (typeof FormData !== 'undefined' && options.data instanceof FormData) {
					return false;
				}
				if (typeof Blob !== 'undefined' && options.data instanceof Blob) {
					return false;
				}
				return true;
			}

			function createLegacyLikeXhr(result) {
				return {
					status: result.status,
					responseJSON: result.data,
					responseText: typeof result.data === 'string' ? result.data : JSON.stringify(result.data || {}),
					getResponseHeader: function(name) {
						return result.headers ? result.headers.get(name) : null;
					}
				};
			}

			function installSecureAjaxBridge() {
				if (!window.jQuery || !$.ajax || $.ajax.__secureBridgeInstalled) {
					return;
				}

				originalJqueryAjax = $.ajax.bind($);
				var bridgedAjax = function(urlOrOptions, maybeOptions) {
					var options = {};
					if (typeof urlOrOptions === 'string') {
						options = $.extend(true, {}, maybeOptions || {}, { url: urlOrOptions });
					} else {
						options = $.extend(true, {}, urlOrOptions || {});
					}

					if (!canUseSecureAjaxBridge(options)) {
						return originalJqueryAjax(options);
					}

					var deferred = $.Deferred();
					secureApiRequest({
						method: options.type || options.method || 'GET',
						url: options.url,
						data: options.data,
						headers: options.headers,
						encryptRequest: options.encryptRequest,
						encryptResponse: options.encryptResponse
					}).then(function(result) {
						var xhrLike = createLegacyLikeXhr(result);
						var ok = result.status >= 200 && result.status < 300;
						if (ok) {
							if (typeof options.success === 'function') {
								options.success(result.data, 'success', xhrLike);
							}
							deferred.resolve(result.data, 'success', xhrLike);
						} else {
							if (typeof options.error === 'function') {
								options.error(xhrLike, 'error', result.data && result.data.message ? result.data.message : 'Request failed');
							}
							deferred.reject(xhrLike, 'error', result.data && result.data.message ? result.data.message : 'Request failed');
						}
						if (typeof options.complete === 'function') {
							options.complete(xhrLike, ok ? 'success' : 'error');
						}
					}).catch(function(error) {
						var xhrLike = { status: 0, responseJSON: null, responseText: '', getResponseHeader: function() { return null; } };
						if (typeof options.error === 'function') {
							options.error(xhrLike, 'error', error && error.message ? error.message : 'Request failed');
						}
						if (typeof options.complete === 'function') {
							options.complete(xhrLike, 'error');
						}
						deferred.reject(xhrLike, 'error', error && error.message ? error.message : 'Request failed');
					});

					return deferred.promise();
				};

				bridgedAjax.__secureBridgeInstalled = true;
				$.ajax = bridgedAjax;
			}

			installSecureAjaxBridge();

			// ── Activity-based session management ──────────────────────────────
			// Track user activity; refresh token only when active.
			// If inactive for 1 hour → auto logout on next check.
			var INACTIVITY_LIMIT_MS = 60 * 60 * 1000; // 1 hour
			var TOKEN_REFRESH_INTERVAL_MS = 2 * 60 * 1000; // every 2 min

			function updateLastActivity() {
				try { localStorage.setItem('_lastActivity', String(Date.now())); } catch (e) {}
			}

			function getLastActivity() {
				try { return parseInt(localStorage.getItem('_lastActivity') || '0', 10); } catch (e) { return 0; }
			}

			function isUserActive() {
				var last = getLastActivity();
				return last > 0 && (Date.now() - last) < INACTIVITY_LIMIT_MS;
			}

			// Record activity on any user interaction
			['mousemove', 'mousedown', 'keydown', 'scroll', 'touchstart', 'click'].forEach(function(evt) {
				document.addEventListener(evt, updateLastActivity, { passive: true, capture: true });
			});
			updateLastActivity(); // mark active on page load

			// Periodic check: refresh if active, logout if inactive
			setInterval(function() {
				if (!getStoredJwtToken()) { return; } // already logged out
				if (isUserActive()) {
					refreshAccessTokenInBackground();
				} else {
					// Inactive for >= 1 hour → logout
					try { localStorage.removeItem('jwtToken'); } catch (e) {}
					try { localStorage.removeItem('_lastActivity'); } catch (e) {}
					window.location.replace('<s:url value="/adminlogin"/>');
				}
			}, TOKEN_REFRESH_INTERVAL_MS);
			// ────────────────────────────────────────────────────────────────────

			function refreshAccessTokenSync() {
				if (isRefreshingToken) {
					// Wait for in-flight refresh to finish (up to 5s)
					var waited = 0;
					while (isRefreshingToken && waited < 5000) {
						var xhr = new XMLHttpRequest();
						xhr.open('GET', 'data:,', false); // 50ms sync sleep
						try { xhr.timeout = 50; xhr.send(); } catch(e) {}
						waited += 50;
					}
					// After waiting, check if token was refreshed
					var t = '';
					try { t = localStorage.getItem('jwtToken') || ''; } catch(e) {}
					return !!t;
				}
				isRefreshingToken = true;
				var refreshed = false;
				(originalJqueryAjax || $.ajax)({
					type: 'POST',
					url: '<s:url value="/api/auth/refresh"/>',
					async: false,
					success: function(jsondata, textStatus, xhr) {
						if (xhr.status === 200 && jsondata && jsondata.token) {
							try { localStorage.setItem('jwtToken', jsondata.token); } catch (e) {}
							refreshed = true;
						}
					}
				});
				isRefreshingToken = false;
				return refreshed;
			}

			function refreshAccessTokenInBackground() {
				if (isRefreshingToken) {
					return;
				}
				isRefreshingToken = true;
				(originalJqueryAjax || $.ajax)({
					type: 'POST',
					url: '<s:url value="/api/auth/refresh"/>',
					success: function(jsondata, textStatus, xhr) {
						if (xhr.status === 200 && jsondata && jsondata.token) {
							try { localStorage.setItem('jwtToken', jsondata.token); } catch (e) {}
						}
					},
					complete: function(xhr) {
						isRefreshingToken = false;
						if (xhr && xhr.status === 401) {
							try { localStorage.removeItem('jwtToken'); } catch (e) {}
							window.location.replace('<s:url value="/adminlogin"/>');
						}
					}
				});
			}

			$.ajaxPrefilter(function(options, originalOptions, jqXHR) {
				var token = '';
				var csrfToken = '';
				var originalMethod = (options.type || options.method || 'GET').toUpperCase();
				try {
					token = localStorage.getItem('jwtToken') || '';
				} catch (e) {}
				csrfToken = ensureCsrfToken();

				options._originalOptions = originalOptions;
				if (options.url) { options.url = normalizeApiUrl(options.url); }
				var isApiRoute = isInternalApiUrl(options.url);

				if (isApiRoute && token) {
					jqXHR.setRequestHeader('Authorization', 'Bearer ' + token);
					jqXHR.setRequestHeader('X-Auth-Token', token);
				}
				if (isApiRoute && originalMethod === 'GET') {
					var split = splitUrlAndQuery(options.url);
					var mergedQuery = $.extend({}, split.queryObj, toQueryObject(options.data));
					options.url = split.baseUrl;
					options.data = JSON.stringify({ __transportQuery: mergedQuery });
					options.contentType = 'application/json; charset=utf-8';
					options.processData = false;
					options.type = 'POST';
					options.method = 'POST';
					jqXHR.setRequestHeader('X-Internal-Method-Override', 'GET');
				}

				if (isApiRoute && csrfToken) {
					jqXHR.setRequestHeader('X-CSRF-Token', csrfToken);
				}
			});

			$(document).ajaxError(function(event, jqXHR, settings) {
				if (!settings || !settings.url || !isInternalApiUrl(settings.url)) {
					return;
				}
				if (settings.url.indexOf('/api/loginadmin') !== -1 || settings.url.indexOf('/api/auth/refresh') !== -1) {
					return;
				}
				if (jqXHR.status !== 401 || settings._retry) {
					return;
				}

				if (!refreshAccessTokenSync()) {
					try {
						localStorage.removeItem('jwtToken');
					} catch (e) {}
					window.location.replace('<s:url value="/adminlogin"/>');
					return;
				}

				var retryOptions = $.extend(true, {}, settings);
				retryOptions._retry = true;
				(originalJqueryAjax || $.ajax)(retryOptions);
			});
    //  console.log("logo==>"+${appName})
     
      $("#logo").html('${appName}')
      $(document).ready(function(){
	//	leftMenu();
	
	 $(".fa-arrow-circle-o-down").click(function(){
					          $(".toggle-container").slideToggle(400);
					        });	

	  $(".toggle-link").click(function(){
	        $(".toggle-content").slideToggle(400);
	      });
		getMessage();
		console.log("sjak")
		$(".toggle-btn.btn-rightmenu").click(function(){
			$(".responsive-menu").toggleClass("active");
			$(this).toggleClass("active");
			$("#side-menubar").removeClass("active");
			$(".toggle-btn.btn-left").removeClass("active"); 
		});

		$(".cross-menu").click(function(){
			$(".responsive-menu").removeClass('active');
			$(".toggle-btn.btn-rightmenu").removeClass('active');
		});

		$(".d-cancel-btn").click(function(){
			$(".self_chip_deposite_Popup").removeClass('active');
		});
		$(".back-d-btn").click(function(){
			$(".self_chip_deposite_Popup").removeClass('active');
		});
		headerData();
		ensureCsrfToken();
		if (!backgroundRefreshTimer) {
			backgroundRefreshTimer = setInterval(function() {
				refreshAccessTokenInBackground();
			}, 90 * 1000); // 90 seconds - refreshes before 2-min refresh token expires
		}
		//findSportByTypeAndStatus();
		
       });
      
        function changePasswordModal(childId,parentId){
            
            
       	    $("#childId").val(childId);
       	    $("#parentId").val(parentId);
    		$(".change_password_Popup").addClass("active");
            $(".d-cancel-btn").click(function(){
              $(".change_password_Popup").removeClass("active");
            });
       }

   function selfchangePasswordModal(childId,parentId){
            
            
       	    $("#childId").val(childId);
       	    $("#parentId").val(parentId);
    		$(".self_change_password_Popup").addClass("active");
            $(".d-cancel-btn").click(function(){
              $(".self_change_password_Popup").removeClass("active");
            });
       }
        
		async function selfLogoutAdmin(id) {
			try {
				var result = await secureApiRequest({
					method: 'GET',
					url: '<s:url value="/api/logout?id="/>' + id
				});
				if (result.status === 200) {
					try { localStorage.removeItem('jwtToken'); } catch (e) {}
					location.replace('<s:url value="/admin"/>');
				}
			} catch (e) {
				console.log('selfLogoutAdmin failed', e);
			}
		}
		async function getMessage(){
			try {
				var result = await secureApiRequest({
					method:'GET',
					url:'<s:url value="/api/getMessage"/>?msgtype=O'
				});
				var jsondata = result.data || {};
				if (result.status === 200) {
					if (userType == 6) {
						$("#message_marquee").append('<i style="font-weight: normal;">Sabhi se anurodh hai kripya apna settlemt  jalti se jaldi Krva le nhi to unki id band kr di jayegei. diye gere numbers se sampark  kre. 74153 84638,+1 (716) 815-6061</i>');
					} else {
						$("#message_marquee").append('<i style="font-weight: normal;">' + (jsondata.message || '') + ' </i>');
					}
				}
			} catch (e) {
				console.log('getMessage failed', e);
			}
		} 
        
  function chipDepositeModal(childId,parentId){
            
            
       	    $("#childId").val(childId);
       	    $("#parentId").val(parentId);
    		$(".self_chip_deposite_Popup").addClass("active");
            $(".d-cancel-btn").click(function(){
              $(".self_chip_deposite_Popup").removeClass("active");
            });
            headerData();
       }
  
async function depositeChipSelf(){

	  var $valid = $("#self_chip_deposite").valid();
		if($valid){
			  var data ={
	 				  userid:'${user.userid}',
	 				  parentPassword :$("#adminPassword").val(),
	 				 chips :$("#newadminBalance").val()
	 		  };
			  try {
				  var result = await secureApiRequest({
					  method:'POST',
					  url:'<s:url value="/api/addChipToAdmin"/>',
					  data:data,
					  encryptRequest:true,
					  encryptResponse:true
				  });
				  var jsondata = result.data || {};
				  if (jsondata.message && jsondata.type && jsondata.title) {
					  showMessage(jsondata.message,jsondata.type,jsondata.title);
				  }
				  if (result.status === 200 && jsondata.type === 'success') {
					  $(".self_chip_deposite_Popup").removeClass("active");
					  document.getElementById("self_chip_deposite").reset();
					  headerData();
				  }
			  } catch (e) {
				  showMessage('Unable to process request','error','Oops...');
			  }
			}
	  	
	 	
   }
  
  async function headerData(){
  	try {
  		var result = await secureApiRequest({
			method:'POST',
			url:'<s:url value="/api/headerData"/>',
			data:{
				parentId:'${user.parentid}',
				id:'${user.id}'
			},
			encryptRequest:true,
			encryptResponse:true
		});
		var jsondata = result.data;
		if (result.status === 200 && jsondata) {
			 console.log(jsondata.creditRef);
			 $("#creditref").html(jsondata.creditRef);
			 $("#totalmassterbalance").html(jsondata.totalMasterBalance);
			 $("#totalmassterbalance").html(jsondata.totalMasterBalance);
			 $("#availablebalance").html(jsondata.availableBalance);
			 $("#uplinebalance").html(jsondata.uplineAmount);
			 $("#downlinecreditref").html(jsondata.downlinecreditRef);
			 $("#downlineWithProfitLoss").html(jsondata.downlineWithProfitLoss);
			 $("#myProfitLoss").html(jsondata.myProfitLoss);
			 $("#availableBalanceWithPnl").html(jsondata.availableBalanceWithPnl);
			 $("#downlinecreditRef").html(jsondata.downlinecreditRef);
			 $("#avaltodistribute").html(',(Aval Balance :'+jsondata.availableBalance+')');
			 $("#currentadminBalance").val(jsondata.availableBalanceWithPnl);
		}
  	} catch (e) {
  		console.log('headerData failed', e);
  	}
  }

  async function logoutUser()
  { 
		try {
			var result = await secureApiRequest({
				method:'GET',
				url:'<s:url value="/api/checklogoutUser"/>'
			});
			if (result.status === 200) {
				location.replace("<s:url value="/"/>");
			}
		} catch (e) {
			console.log('logoutUser failed', e);
		}
  } 
  
  async function checklogoutUserNew()
  { 
		try {
			var result = await secureApiRequest({
				method:'GET',
				url:'<s:url value="/api/checklogoutUserNew/${user.id}"/>'
			});
			if (result.status === 204) {
				location.replace("<s:url value="/"/>");
			}
		} catch (e) {
			console.log('checklogoutUserNew failed', e);
		}
  } 

  async function findSportByTypeAndStatus() { 
		try {
			var result = await secureApiRequest({
				method:'GET',
				url:'<s:url value="/api/findSportByTypeAndStatus"/>'
			});
			var jsondata = result.data || [];
			$.each(jsondata, function(key,value){
				 $('#livemarket').append('<li><a href="<s:url value="/casino/'+value.sportId+'"/>">'+value.name+'</a></li>');
			});
		} catch (e) {
			console.log('findSportByTypeAndStatus failed', e);
		}
  } 
  setInterval(function (){ 
   if(userType != 4){
	  logoutUser();
	 }
 
}, 3000);

/*
  setInterval(function (){ 
	   if(userType !=6){
		  checklogoutUserNew();
		 }
	 
	}, 10000);
*/
  async function getAddminBet(){		    	
		try {
			var result = await secureApiRequest({
				method:'GET',
				url:betlist_base_url+"/api/getAddminBetCasino/${eventid}/${user.usertype}/${user.id}"
			});
			var jsondata = result.data || {};
			if (result.status === 200) {
				$("#matchedCount").val(jsondata.betscount);
				$("#matched-betsCount").text("Matched-Bets(" + jsondata.betscount + ")");
				$("#match-bet").html('');
				var source = $("#matchedBetsHandler").html();
				var template = Handlebars.compile(source);
				$("#match-bet").append(template({ data: jsondata.bets }));
			}
		} catch (e) {
			console.log('getAddminBet failed', e);
		}
	}	


  
window.onload = function() {
	var domain = window.location.hostname;
	if (domain.startsWith("www.")) {
		domain = domain.replace("www.", "");
	}
	if (domain.startsWith("admin.")) {
		domain = domain.replace("admin.", "");
	}
	domain = domain.split('.')[0];
	$('#domainnameinner').text(domain.toUpperCase());
	};
       </script>
       
        <input type ="hidden" value="" id="match_Id">
     