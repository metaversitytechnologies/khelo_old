package com.exchange.api.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Optional;

import org.apache.tomcat.util.http.fileupload.impl.SizeLimitExceededException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.exchange.api.bean.ClientLoginBanner;
import com.exchange.api.repositiry.ClientLoginBannerRepository;

@Service
public class FileStorageService {

//	private final Path fileStorageLocation;

	@Autowired
	private AmazonS3 amazonS3;

//	@Value("${amazonProperties.bucketName}")
	public String bucketName = "s3buket";

/*
	@Autowired
	public FileStorageService(FileStorageProperties fileStorageProperties) {
		this.fileStorageLocation = Paths.get(fileStorageProperties.getUploadDir()).toAbsolutePath().normalize();
		try {
			Files.createDirectories(this.fileStorageLocation);
		} catch (Exception ex) {
//			logger.error(ex);
			throw new ErrorMessageCustomException("Could not create the directory where the uploaded files will be stored."+
					ex, false);
		}
	}
*/
	public String saveFileToS3Bucket_old(MultipartFile file, String logoType)  {
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		Optional<String> fileNameWithoutExtension = getFileNameWithoutExtension(fileName);
		Optional<String> fileExtension = getFileExtension(fileName);
		long timeMillisecond = new Date().getTime();
		String newFileName = fileNameWithoutExtension.get() + "_" + timeMillisecond + "." + fileExtension.get();
		ObjectMetadata metadata = new ObjectMetadata();
		metadata.setContentLength(file.getSize());
		metadata.setContentType(file.getContentType());
		ClientLoginBanner clientBanner = clientLoginBannerRepository.findByImagetype("desktop".equals(logoType)?"CLIENT_BANNER_DESKTOP":"CLIENT_BANNER_MOBILE");
		if (null == clientBanner) clientBanner = new ClientLoginBanner();
		clientBanner.setImagetype("desktop".equals(logoType)?"CLIENT_BANNER_DESKTOP":"CLIENT_BANNER_MOBILE");
		clientBanner.setImagepath("https://s3buket.blr1.cdn.digitaloceanspaces.com/" + newFileName);
		try {
//			amazonS3.putObject(new PutObjectRequest(bucketName, newFileName, file.getInputStream(),metadata));
			amazonS3.putObject(new PutObjectRequest (bucketName, newFileName, convertMultiPartToFile(file)).withCannedAcl(CannedAccessControlList.PublicRead));
			clientLoginBannerRepository.save(clientBanner);
		}
		catch (SizeLimitExceededException ex){
//			throw new ErrorMessageCustomException("File Size Exceed", false);
			ex.printStackTrace();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return newFileName;
	}
	
	private static final String SPACE_NAME = "antpro";

    public String saveFileToS3Bucket(MultipartFile multipartFile, String logoType) throws IOException {
        String fileName = multipartFile.getOriginalFilename();
        InputStream inputStream = multipartFile.getInputStream();

        // Set metadata (optional)
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(multipartFile.getSize());
        metadata.setContentType(multipartFile.getContentType());
        Optional<String> fileNameWithoutExtension = getFileNameWithoutExtension(fileName);
		Optional<String> fileExtension = getFileExtension(fileName);
        long timeMillisecond = new Date().getTime();
        String newFileName = fileNameWithoutExtension.get() + "_" + timeMillisecond + "." + fileExtension.get();
        // Upload directly to S3
        amazonS3.putObject(new PutObjectRequest(SPACE_NAME, newFileName, inputStream, metadata)
                .withCannedAcl(CannedAccessControlList.PublicRead));
        
        
        ClientLoginBanner clientBanner = clientLoginBannerRepository.findByImagetype("desktop".equals(logoType)?"CLIENT_BANNER_DESKTOP":"CLIENT_BANNER_MOBILE");
		if (null == clientBanner) clientBanner = new ClientLoginBanner();
		clientBanner.setImagetype("desktop".equals(logoType)?"CLIENT_BANNER_DESKTOP":"CLIENT_BANNER_MOBILE");
		clientBanner.setImagepath("https://"+SPACE_NAME+".blr1.cdn.digitaloceanspaces.com/" + newFileName);
		clientLoginBannerRepository.save(clientBanner);
        return newFileName; // Return the stored filename
    }

//    public String getFileUrl(String fileName) {
//        return s3Client.getUrl(SPACE_NAME, fileName).toString();
//    }

    private File convertMultiPartToFile(MultipartFile file) throws IOException {
        File convFile = new File(file.getOriginalFilename());
        FileOutputStream fos = new FileOutputStream(convFile);
        fos.write(file.getBytes());
        fos.close();
        return convFile;
    }

	
//	private File convertMultiPartToFile(MultipartFile file) throws IOException {
//        File convFile = new File(file.getOriginalFilename());
//        FileOutputStream fos = new FileOutputStream(convFile);
//        fos.write(file.getBytes());
//        fos.close();
//        return convFile;
//    }

	public Optional<String> getFileExtension(String filename) {
		return Optional.ofNullable(filename).filter(f -> f.contains("."))
				.map(f -> f.substring(filename.lastIndexOf(".") + 1));
	}

	public Optional<String> getFileNameWithoutExtension(String filename) {
		return Optional.ofNullable(filename).filter(f -> f.contains("."))
				.map(f -> f.substring(0, filename.lastIndexOf(".")));
	}

	public String uploadFile(MultipartFile file) {
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		Optional<String> fileNameWithoutExtension = getFileNameWithoutExtension(fileName);
		Optional<String> fileExtension = getFileExtension(fileName);
		long timeMillisecond = new Date().getTime();
		String newFileName = fileNameWithoutExtension.get() + "_" + timeMillisecond + "." + fileExtension.get();
		File fileObj=null;
		try {
			fileObj = convertFileIntofile(file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		amazonS3.putObject(new PutObjectRequest(bucketName, newFileName, fileObj));
		fileObj.delete();
		return "File Uploaded";
	}

	private File convertFileIntofile(MultipartFile file) throws IOException {
		File convertFile = new File(file.getOriginalFilename());
		FileOutputStream fos = new FileOutputStream(convertFile);
	    fos.write(file.getBytes());
	    fos.close();
		return convertFile;
	}
	
	public String uploadFiles(MultipartFile multipartFile) {

	    String fileUrl = "";
	    try {
	        File file = convertFileIntofile(multipartFile);
	        String fileName = generateFileName(multipartFile);
	        file.delete();
	    } catch (Exception e) {
	       e.printStackTrace();
	    }
	    return fileUrl;
	}
	
	private String generateFileName(MultipartFile multiPart) {
	    return new Date().getTime() + "-" + multiPart.getOriginalFilename().replace(" ", "_");
	}
	
	
	@Autowired
	ClientLoginBannerRepository clientLoginBannerRepository;
}