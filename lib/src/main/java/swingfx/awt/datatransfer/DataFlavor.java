package swingfx.awt.datatransfer;

import java.io.Reader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/**
 * A class that encapsulates the concept of data format as used for clipboard transfers and drag and drop.
 */
public class DataFlavor implements Serializable, Cloneable {

    public static final DataFlavor stringFlavor = new DataFlavor(String.class, "Unicode String");
    public static final DataFlavor imageFlavor = new DataFlavor(swingfx.awt.Image.class, "Image");
    public static final DataFlavor plainTextFlavor = new DataFlavor("text/plain; charset=unicode; class=java.io.InputStream", "Plain Text");
    public static final DataFlavor javaFileListFlavor = new DataFlavor("application/x-java-file-list; class=java.util.List", "File List");

    public static final String javaSerializedObjectMimeType = "application/x-java-serialized-object";
    public static final String javaJVMLocalObjectMimeType = "application/x-java-jvm-local-objectref";
    public static final String javaRemoteObjectMimeType = "application/x-java-remote-object";

    private Class<?> representationClass;
    private String mimeType;
    private String humanPresentableName;

    public DataFlavor() {}

    public DataFlavor(Class<?> representationClass, String humanPresentableName) {
        this.representationClass = representationClass;
        this.humanPresentableName = humanPresentableName;
        this.mimeType = "application/x-java-serialized-object; class=" + (representationClass != null ? representationClass.getName() : "java.lang.Object");
    }

    public DataFlavor(String mimeType, String humanPresentableName) {
        this.mimeType = mimeType;
        this.humanPresentableName = humanPresentableName;
        this.representationClass = Object.class;
    }

    public DataFlavor(String mimeType) throws ClassNotFoundException {
        this.mimeType = mimeType;
        this.humanPresentableName = mimeType;
        this.representationClass = Object.class;
    }

    public Class<?> getRepresentationClass() {
        return representationClass;
    }

    public String getMimeType() {
        return mimeType;
    }

    public String getHumanPresentableName() {
        return humanPresentableName;
    }

    public void setHumanPresentableName(String humanPresentableName) {
        this.humanPresentableName = humanPresentableName;
    }

    public boolean isMimeTypeEqual(String mimeType) {
        if (this.mimeType == null || mimeType == null) return false;
        return this.mimeType.equalsIgnoreCase(mimeType);
    }

    public boolean isMimeTypeEqual(DataFlavor dataFlavor) {
        return dataFlavor != null && isMimeTypeEqual(dataFlavor.getMimeType());
    }

    public boolean isFlavorTextType() {
        return equals(stringFlavor) || (mimeType != null && mimeType.startsWith("text/"));
    }

    public boolean isFlavorJavaFileListType() {
        return equals(javaFileListFlavor) || (mimeType != null && mimeType.startsWith("application/x-java-file-list"));
    }

    public boolean isRepresentationClassSerializable() {
        return representationClass != null && Serializable.class.isAssignableFrom(representationClass);
    }

    public boolean isRepresentationClassReader() {
        return representationClass != null && Reader.class.isAssignableFrom(representationClass);
    }

    public Reader getReaderForText(Transferable transferable) throws UnsupportedFlavorException, java.io.IOException {
        if (transferable == null) {
            throw new UnsupportedFlavorException(this);
        }
        Object data = transferable.getTransferData(this);
        if (data instanceof Reader reader) {
            return reader;
        }
        if (data instanceof InputStream inputStream) {
            return new InputStreamReader(inputStream);
        }
        if (data instanceof String string) {
            return new StringReader(string);
        }
        throw new UnsupportedFlavorException(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataFlavor that = (DataFlavor) o;
        return Objects.equals(representationClass, that.representationClass) &&
                Objects.equals(mimeType, that.mimeType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(representationClass, mimeType);
    }

    @Override
    public String toString() {
        return getClass().getName() + "[mimetype=" + mimeType + ";representationclass=" + (representationClass != null ? representationClass.getName() : "null") + "]";
    }
}
