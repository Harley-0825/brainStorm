
import components.standard.Standard;
/**
 * Kernel interface for InformationEntry.
 *
 * <p>
 * The kernel defines the minimal set of primary operations needed to
 * manipulate an InformationEntry object.
 * </p >
 */
public interface InformationEntryKernel extends Standard<InformationEntry> {

    /**
     * Updates the content of this information entry.
     *
     * @param newContent
     *            the new content to replace the current content
     * @updates this
     * @ensures this.content = newContent
     */
    void updateContent(String newContent);

}