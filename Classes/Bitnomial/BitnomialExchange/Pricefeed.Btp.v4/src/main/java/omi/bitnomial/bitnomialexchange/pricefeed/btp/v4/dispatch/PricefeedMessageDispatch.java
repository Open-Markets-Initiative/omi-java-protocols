package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.dispatch;

import java.util.Optional;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.BlockTrade;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Book;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Level;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ListProductsRequest;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ProductListing;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ProductListingEnd;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Subscribe;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.SubscribeAll;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Trade;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Unsubscribe;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Selects the message a Pricefeed Message branch holds by its Pricefeed Message Type.
 */
public final class PricefeedMessageDispatch {

    private PricefeedMessageDispatch() {
    }

    /**
     * Decodes the message a Pricefeed Message Type selects.
     *
     * @param pricefeedMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char pricefeedMessageType, byte[] data, int offset, int end) {
        Message message;
        if (pricefeedMessageType == 'S') {
            message = new Subscribe();
        } else if (pricefeedMessageType == 'U') {
            message = new Unsubscribe();
        } else if (pricefeedMessageType == 'A') {
            message = new SubscribeAll();
        } else if (pricefeedMessageType == 'Q') {
            message = new ListProductsRequest();
        } else if (pricefeedMessageType == 'P') {
            message = new ProductListing();
        } else if (pricefeedMessageType == 'E') {
            message = new ProductListingEnd();
        } else if (pricefeedMessageType == 'T') {
            message = new Trade();
        } else if (pricefeedMessageType == 'L') {
            message = new Level();
        } else if (pricefeedMessageType == 'B') {
            message = new Book();
        } else if (pricefeedMessageType == 'X') {
            message = new BlockTrade();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
